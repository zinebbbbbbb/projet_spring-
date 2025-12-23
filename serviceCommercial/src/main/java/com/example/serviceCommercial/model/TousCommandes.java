package com.example.serviceCommercial.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "tous_commandes")
@ToString
@NoArgsConstructor
public class TousCommandes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long codeTousCmd;
   private Long codeCmd;
   private String client;
   private Long codePdt;
   private Integer qteCmd;
    private LocalDate dateCmd;

}
