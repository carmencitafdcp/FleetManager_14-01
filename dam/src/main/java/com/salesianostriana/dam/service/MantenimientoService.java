package com.salesianostriana.dam.service;

import com.salesianostriana.dam.repository.MantenimientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MantenimientoService {
    private final MantenimientoRepository mantenimientoRepository;
}
