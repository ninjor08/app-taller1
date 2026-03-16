package com.itsqmet.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "exploracion")
public class Exploracion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_exploracion")
    private Integer idExploracion;

    @Column(name = "fecha_exploracion")
    private LocalDate fechaExploracion;

    @Column(name = "volumen_estimado")
    private BigDecimal volumenEstimado;

    @Column(name = "observaciones")
    private String observaciones;

    @Column(name = "id_pozo")
    private Integer idPozo;

    @Column(name = "id_tecnico")
    private Integer idTecnico;

    @Column(name = "id_equipo")
    private Integer idEquipo;

    public Integer getIdExploracion() {
        return idExploracion;
    }

    public void setIdExploracion(Integer idExploracion) {
        this.idExploracion = idExploracion;
    }

    public LocalDate getFechaExploracion() {
        return fechaExploracion;
    }

    public void setFechaExploracion(LocalDate fechaExploracion) {
        this.fechaExploracion = fechaExploracion;
    }

    public BigDecimal getVolumenEstimado() {
        return volumenEstimado;
    }

    public void setVolumenEstimado(BigDecimal volumenEstimado) {
        this.volumenEstimado = volumenEstimado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Integer getIdPozo() {
        return idPozo;
    }

    public void setIdPozo(Integer idPozo) {
        this.idPozo = idPozo;
    }

    public Integer getIdTecnico() {
        return idTecnico;
    }

    public void setIdTecnico(Integer idTecnico) {
        this.idTecnico = idTecnico;
    }

    public Integer getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(Integer idEquipo) {
        this.idEquipo = idEquipo;
    }
}

