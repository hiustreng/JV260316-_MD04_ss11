package com.example.pharmacy.service;

import com.example.pharmacy.entity.Medicine;
import com.example.pharmacy.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class MedicineService {

    private final MedicineRepository medicineRepository;
    private final RedissonClient redissonClient;

    // Bai 1: Cache-aside pattern
    @Cacheable(value = "medicines", key = "#id")
    public Medicine getMedicineById(Long id) {
        return medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Khong tim thay thuoc ID: " + id));
    }

    // Bai 2: Xoa cache khi cap nhat thong tin thuoc
    @CacheEvict(value = "medicines", key = "#medicine.id")
    public Medicine updateMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    // Bai 4: Distributed Lock voi Redisson chong ban am kho
    public String sellMedicine(Long id) {
        String lockKey = "lock:medicine:" + id;
        RLock lock = redissonClient.getLock(lockKey);

        try {
            boolean isLocked = lock.tryLock(3, 5, TimeUnit.SECONDS);
            if (!isLocked) {
                return "He thong dang ban, vui long thu lai!";
            }

            Medicine medicine = medicineRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Khong tim thay thuoc!"));

            if (medicine.getQuantity() <= 0) {
                return "San pham da het hang!";
            }

            medicine.setQuantity(medicine.getQuantity() - 1);
            if (medicine.getQuantity() == 0) {
                medicine.setStatusStock("OUT_OF_STOCK");
            }
            medicineRepository.save(medicine);

            return "Thanh toan thanh cong thuoc: " + medicine.getMedicineName();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Loi he thong!";
        } finally {
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }
}
