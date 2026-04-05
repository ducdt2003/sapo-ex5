package com.example.sapo_ex5.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductId implements Serializable {
    private Integer danhmucId;
    private Integer khoId;
}