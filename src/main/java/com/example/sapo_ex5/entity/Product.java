package com.example.sapo_ex5.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "products")
@IdClass(ProductId.class) // Đánh dấu dùng khóa kép
@Data
public class Product {
    private String id;
    private String maSp;
    @Id
    private Integer danhmucId;
    @Id private Integer khoId;
    private String ten;
    private Double gia;
    private String moTa;
    private Float soLuongDaBan;
}