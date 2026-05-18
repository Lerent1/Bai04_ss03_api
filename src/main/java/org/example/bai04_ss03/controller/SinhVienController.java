package org.example.bai04_ss03.controller;

import org.example.bai04_ss03.entity.SinhVien;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class SinhVienController {

    @GetMapping(
            value = "/sinhvien",
            produces = {
                    "application/json",
                    "application/xml"
            }
    )
    public List<SinhVien> getAllSinhVien() {

        List<SinhVien> list = new ArrayList<>();

        list.add(new SinhVien("SV001", "Nguyen Van A", 8.5));
        list.add(new SinhVien("SV002", "Tran Thi B", 7.2));
        list.add(new SinhVien("SV003", "Le Van C", 9.1));

        return list;
    }
}
