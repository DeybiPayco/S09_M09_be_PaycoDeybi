package com.soundwave.soundwave_api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "videojuegos")
public class Videojuego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String titulo;
    private String desarrollador;
    private String plataforma;
    private String genero;
    private BigDecimal precio;

    @Column(name = "url_imagen")
    private String urlImagen;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;
}
