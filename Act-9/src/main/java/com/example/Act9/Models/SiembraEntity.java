package com.example.Act9.Models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "siembras")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"lote", "agroquimicos"})   
public class SiembraEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
   
     @Column
    private LocalDate fechaInicio;

    @Column
    private String estado;

    @ManyToOne
    @JoinColumn(name = "lote_id", nullable = false)
    private LoteEntity lote;

    @ManyToOne
    @JoinColumn(name = "cultivo_id", nullable = false)
    private CultivoEntity cultivo;

    @ManyToMany
    @JoinTable(
        name = "siembra_agroquimico",
        joinColumns = @JoinColumn(name = "siembra_id"),
        inverseJoinColumns = @JoinColumn(name = "agroquimico_id")
    )
    private List<AgroquimicoEntity> agroquimicos = new ArrayList<>();
}
