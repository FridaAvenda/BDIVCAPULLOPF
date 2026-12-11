package com.capullo.salon.dto;

public class EstadisticaCategoriaDTO {
    private String categoria;
    private Long totalServicios;
    private Double precioPromedio;

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public Long getTotalServicios() { return totalServicios; }
    public void setTotalServicios(Long totalServicios) { this.totalServicios = totalServicios; }
    public Double getPrecioPromedio() { return precioPromedio; }
    public void setPrecioPromedio(Double precioPromedio) { this.precioPromedio = precioPromedio; }
}
