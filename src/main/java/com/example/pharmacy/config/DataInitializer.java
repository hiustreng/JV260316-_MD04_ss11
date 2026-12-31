package com.example.pharmacy.config;

import com.example.pharmacy.entity.Medicine;
import com.example.pharmacy.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final MedicineRepository medicineRepository;

    @Override
    public void run(String... args) {
        if (medicineRepository.count() == 0) {
            medicineRepository.save(Medicine.builder()
                    .medicineName("Panadol Extra")
                    .description("Giam dau, ha sot")
                    .price(25000.0)
                    .quantity(1) // De test Bai 4: chi con 1 san pham cuoi cung
                    .statusStock("IN_STOCK")
                    .expiryDate(LocalDate.of(2028, 12, 31))
                    .build());

            medicineRepository.save(Medicine.builder()
                    .medicineName("Vitamin C 500mg")
                    .description("Tang cuong de khang")
                    .price(45000.0)
                    .quantity(50)
                    .statusStock("IN_STOCK")
                    .expiryDate(LocalDate.of(2028, 6, 30))
                    .build());
        }
    }
}
