package com.example.Act9.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "suelos")
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "lote")

public class SueloEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column
    private String tipo;

    @Column
    private Double ph;

    @OneToOne
    @JoinColumn(name = "lote_id", nullable = false)
    private LoteEntity lote;
}
