package com.salesianostriana.dam.repository;

import com.salesianostriana.dam.model.EstadoVehiculo;
import com.salesianostriana.dam.model.Vehiculo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehiculoRepository extends JpaRepository <Vehiculo, Long> {
    Page<Vehiculo> findByEstado(EstadoVehiculo estado, Pageable pageable);
}
