package com.salesianostriana.dam.repository;

import com.salesianostriana.dam.model.Asignacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AsignacionRepository extends JpaRepository<Asignacion, Long> {
    Optional<Asignacion> findByVehiculoIdAndFechaFinIsNull(Long vehiculoId);
    Optional<Asignacion> findByConductorIdAndFechaFinIsNull(Long conductorId);
}
