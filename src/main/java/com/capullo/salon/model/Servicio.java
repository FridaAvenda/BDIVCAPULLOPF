package com.capullo.salon.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "servicios")
@CompoundIndex(name = "cat_precio_idx", def = "{'categoria': 1, 'precio': 1}")
public class Servicio {
    @Id
    private String id;
    private String nombre;
    private String categoria;
    private Double precio;
    private Boolean disponible;
    private List<InsumoRequerido> insumos = new ArrayList<>();

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public Boolean getDisponible() { return disponible; }
    public void setDisponible(Boolean disponible) { this.disponible = disponible; }
    public List<InsumoRequerido> getInsumos() { return insumos; }
    public void setInsumos(List<InsumoRequerido> insumos) { this.insumos = insumos; }
}
