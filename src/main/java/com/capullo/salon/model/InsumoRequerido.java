package com.capullo.salon.model;

public class InsumoRequerido {
    private String nombre;
    private Integer cantidad;

    public InsumoRequerido() {}
    public InsumoRequerido(String nombre, Integer cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}
