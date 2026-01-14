package com.salesianostriana.dam.service;

import com.salesianostriana.dam.model.Asignacion;
import com.salesianostriana.dam.repository.AsignacionRepository;
import com.salesianostriana.dam.repository.ConductorRepository;
import com.salesianostriana.dam.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AsignacionService {
    private final AsignacionRepository asignacionRepository;
    private final VehiculoRepository vehiculoRepository;
    private final ConductorRepository conductorRepository;


}
