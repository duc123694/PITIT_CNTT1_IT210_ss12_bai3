package org.example.ss12_bai3;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HospitalConfig {

    @Value("${hospital.name}")
    private String hospitalName;

    @PostConstruct
    public void displayConfig() {
        System.out.println("Thông tin cấu hình hệ thống");
        System.out.println("Tên đơn vị: " + hospitalName);
    }
}
