package com.capullo.salon.repository;

import com.capullo.salon.model.Insumo;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.util.List;

public interface InsumoRepository extends MongoRepository<Insumo, String> {
    @Query("{ 'cantidad': { $lte: ?0 } }")
    List<Insumo> buscarStockBajo(Integer limite);

    @Query("{ 'nombre': { $regex: ?0, $options: 'i' } }")
    List<Insumo> buscarPorNombreRegex(String nombre);
}
