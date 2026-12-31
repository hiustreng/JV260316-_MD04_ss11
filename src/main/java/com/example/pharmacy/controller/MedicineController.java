package com.example.pharmacy.controller;

import com.example.pharmacy.entity.Medicine;
import com.example.pharmacy.service.MedicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/medicines")
@RequiredArgsConstructor
public class MedicineController {

    private final MedicineService medicineService;

    // Bai 1: Lay chi tiet thuoc (co @Cacheable)
    @GetMapping("/{id}")
    public ResponseEntity<Medicine> getMedicineById(@PathVariable Long id) {
        return ResponseEntity.ok(medicineService.getMedicineById(id));
    }

    // Bai 2: Cap nhat thuoc (co @CacheEvict)
    @PutMapping("/{id}")
    public ResponseEntity<Medicine> updateMedicine(@PathVariable Long id, @RequestBody Medicine medicine) {
        medicine.setId(id);
        return ResponseEntity.ok(medicineService.updateMedicine(medicine));
    }

    // Bai 4: Test 2 luong song song cung mua san pham cuoi cung
    @PutMapping("/sell/{id}")
    public ResponseEntity<String> sellMedicine(@PathVariable Long id) {
        Thread thread1 = new Thread(() -> {
            String rsBuy = medicineService.sellMedicine(id);
            System.out.println("Nguoi dung 1 : " + rsBuy);
        });
        Thread thread2 = new Thread(() -> {
            String rsBuy = medicineService.sellMedicine(id);
            System.out.println("Nguoi dung 2 : " + rsBuy);
        });
        thread2.start();
        thread1.start();
        return ResponseEntity.ok("Da kich hoat 2 luong mua thuoc ID = " + id + ". Vui long kiem tra Console.");
    }
}
