package com.unlar.biblioexpress.service;

import com.unlar.biblioexpress.dto.MaterialResponseDTO;
import com.unlar.biblioexpress.model.*;
import com.unlar.biblioexpress.repository.MaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
public class MaterialService {

    private final MaterialRepository materialRepository;

    public List<MaterialResponseDTO> listarDisponibles() {
        List<MaterialResponseDTO> disponibles = new ArrayList<>();

        for (Material m : materialRepository.obtenerTodos()) {
            if (m.isDisponible()) {
                String tipo = (m instanceof Libro) ? "Libro" : "Revista";
                String detalle = (m instanceof Libro l)
                        ? "Autor: " + l.getAutor()
                        : "Edición N°: " + ((Revista) m).getNumeroEdicion();

                disponibles.add(new MaterialResponseDTO(
                        m.getCodigo(), m.getTitulo(), tipo, detalle, m.isDisponible()
                ));
            }
        }
        return disponibles;
    }
}
