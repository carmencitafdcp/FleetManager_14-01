package com.salesianostriana.dam.repository;

import com.salesianostriana.dam.model.Mantenimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MantenimientoRepository extends JpaRepository<Mantenimiento, Long> {
    List<Mantenimiento> findByVehiculoId(Long vehiculoId);

    @Query("SELECT m FROM Mantenimiento m " +
            "WHERE m.vehiculo.id = :vehiculoId " +
            "ORDER BY m.fecha DESC")
    List<Mantenimiento> findUltimoByVehiculo(@Param("vehiculoId") Long vehiculoId);
}
