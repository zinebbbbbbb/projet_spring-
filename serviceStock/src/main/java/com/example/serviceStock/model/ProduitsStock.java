package com.example.serviceStock.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProduitsStock{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codeStock;
    private Long codePdt;
    private Integer qtePdt;
}
