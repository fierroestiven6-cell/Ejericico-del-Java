package com.com.sena.sistema_gestion_academica.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class ProgramaRequest {
    @NotBlank
    private String nombre;
    @NotBlank
    private String codigo;
    @NotBlank
    @Pattern(regexp = "Técnico|Tecnólogo")
    private String nivel;
    @Positive
    private int duracion;
    @NotBlank
    @Pattern(regexp = "activo|inactivo")
    private String estado;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }
    public int getDuracion() { return duracion; }
    public void setDuracion(int duracion) { this.duracion = duracion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
