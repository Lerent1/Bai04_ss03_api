package org.example.bai04_ss03.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sinhvien")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class SinhVien {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String maSV;

    private String hoTen;

    private double diemTB;
}