package com.capullo.salon.repository;

import com.capullo.salon.model.Servicio;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.util.List;

public interface ServicioRepository extends MongoRepository<Servicio, String> {
    @Query("{ 'categoria': { $regex: ?0, $options: 'i' }, 'disponible': true }")
    List<Servicio> buscarDisponiblesPorCategoria(String categoria);
}
