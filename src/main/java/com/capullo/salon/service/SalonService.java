package com.capullo.salon.service;

import com.capullo.salon.dto.EstadisticaCategoriaDTO;
import com.capullo.salon.model.*;
import com.capullo.salon.repository.*;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SalonService {

    private final InsumoRepository insumoRepo;
    private final ServicioRepository servicioRepo;
    private final PersonalRepository personalRepo;
    private final MongoTemplate mongoTemplate;

    public SalonService(InsumoRepository insumoRepo, ServicioRepository servicioRepo,
                        PersonalRepository personalRepo, MongoTemplate mongoTemplate) {
        this.insumoRepo = insumoRepo;
        this.servicioRepo = servicioRepo;
        this.personalRepo = personalRepo;
        this.mongoTemplate = mongoTemplate;
    }

    // INSUMOS
    public List<Insumo> listarInsumos(String filtroNombre, Integer stockMax) {
        if (filtroNombre != null && !filtroNombre.isBlank()) {
            return insumoRepo.buscarPorNombreRegex(filtroNombre);
        }
        if (stockMax != null) {
            return insumoRepo.buscarStockBajo(stockMax);
        }
        return insumoRepo.findAll();
    }

    public void guardarInsumo(Insumo insumo) {
        if (insumo.getId() != null && insumo.getId().isBlank()) insumo.setId(null);
        if (insumo.getFechaIngreso() == null) {
            insumo.setFechaIngreso(LocalDateTime.now());
        }
        insumoRepo.save(insumo);
    }

    public Insumo obtenerInsumo(String id) { return insumoRepo.findById(id).orElse(new Insumo()); }
    public void eliminarInsumo(String id) { insumoRepo.deleteById(id); }

    // SERVICIOS
    public List<Servicio> listarServicios(String categoria) {
        if (categoria != null && !categoria.isBlank()) {
            return servicioRepo.buscarDisponiblesPorCategoria(categoria);
        }
        return servicioRepo.findAll();
    }

    public void guardarServicio(Servicio servicio) {
        if (servicio.getId() != null && servicio.getId().isBlank()) servicio.setId(null);
        if (servicio.getDisponible() == null) servicio.setDisponible(true);
        servicioRepo.save(servicio);
    }

    public Servicio obtenerServicio(String id) { return servicioRepo.findById(id).orElse(new Servicio()); }
    public void eliminarServicio(String id) { servicioRepo.deleteById(id); }

    // PERSONAL
    public List<Personal> listarPersonal(String turno) {
        if (turno != null && !turno.isBlank()) {
            return personalRepo.buscarActivosPorTurno(turno);
        }
        return personalRepo.findAll();
    }

    public void guardarPersonal(Personal p) {
        if (p.getId() != null && p.getId().isBlank()) p.setId(null);
        if (p.getFechaIngreso() == null) p.setFechaIngreso(LocalDateTime.now());
        if (p.getActivo() == null) p.setActivo(true);
        personalRepo.save(p);
    }

    public Personal obtenerPersonal(String id) { return personalRepo.findById(id).orElse(new Personal()); }
    public void eliminarPersonal(String id) { personalRepo.deleteById(id); }

    // AGGREGATION PIPELINE
    public List<EstadisticaCategoriaDTO> obtenerEstadisticasServicios() {
        Aggregation agg = Aggregation.newAggregation(
            Aggregation.group("categoria")
                .count().as("totalServicios")
                .avg("precio").as("precioPromedio"),
            Aggregation.project("totalServicios", "precioPromedio")
                .and("_id").as("categoria"),
            Aggregation.sort(Sort.Direction.DESC, "totalServicios")
        );
        AggregationResults<EstadisticaCategoriaDTO> results = 
            mongoTemplate.aggregate(agg, "servicios", EstadisticaCategoriaDTO.class);
        return results.getMappedResults();
    }
}
