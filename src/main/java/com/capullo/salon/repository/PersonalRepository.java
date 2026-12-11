package com.capullo.salon.repository;

import com.capullo.salon.model.Personal;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.util.List;

public interface PersonalRepository extends MongoRepository<Personal, String> {
    @Query("{ 'turno': ?0, 'activo': true }")
    List<Personal> buscarActivosPorTurno(String turno);
}
