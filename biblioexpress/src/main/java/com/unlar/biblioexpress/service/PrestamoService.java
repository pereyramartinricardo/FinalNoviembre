package com.unlar.biblioexpress.service;

import com.unlar.biblioexpress.dto.*;
import com.unlar.biblioexpress.model.*;
import com.unlar.biblioexpress.repository.*;
import com.unlar.biblioexpress.strategy.MultaStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
public class PrestamoService {

    private final MaterialRepository materialRepository;
    private final SocioRepository socioRepository;
    private final Map<String, MultaStrategy> estrategiasMulta;
    private final Map<String, Prestamo> prestamosActivos = new HashMap<>();

    public PrestamoResponseDTO prestar(PrestamoRequestDTO request) {
        Material material = materialRepository.buscarPorCodigo(request.getCodigoMaterial())
                .orElseThrow(() -> new IllegalArgumentException("Material no encontrado: " + request.getCodigoMaterial()));

        if (!material.isDisponible()) {
            throw new IllegalStateException("El material ya se encuentra prestado.");
        }

        Socio socio = socioRepository.buscarPorId(request.getSocioId())
                .orElseThrow(() -> new IllegalArgumentException("Socio no encontrado con ID: " + request.getSocioId()));

        material.setDisponible(false);
        prestamosActivos.put(material.getCodigo(), new Prestamo(material.getCodigo(), socio.getId()));

        return new PrestamoResponseDTO(
                "Préstamo registrado con éxito",
                material.getCodigo(),
                socio.getNombre(),
                0.0
        );
    }

    public PrestamoResponseDTO devolver(DevolucionRequestDTO request) {
        Material material = materialRepository.buscarPorCodigo(request.getCodigoMaterial())
                .orElseThrow(() -> new IllegalArgumentException("Material no encontrado: " + request.getCodigoMaterial()));

        if (material.isDisponible() || !prestamosActivos.containsKey(material.getCodigo())) {
            throw new IllegalStateException("El material no tiene un préstamo activo.");
        }

        Socio socio = socioRepository.buscarPorId(request.getSocioId())
                .orElseThrow(() -> new IllegalArgumentException("Socio no encontrado con ID: " + request.getSocioId()));

        double multaFinal = 0.0;
        if (request.getDiasAtraso() > 0) {
            String claveEstrategia = (request.getTipoEstrategia() != null)
                    ? request.getTipoEstrategia().toUpperCase()
                    : "NORMAL";

            MultaStrategy strategy = estrategiasMulta.getOrDefault(claveEstrategia, estrategiasMulta.get("NORMAL"));
            double multaBase = strategy.calcular(request.getDiasAtraso());
            multaFinal = socio.aplicarBeneficio(multaBase);
        }

        material.setDisponible(true);
        prestamosActivos.remove(material.getCodigo());

        return new PrestamoResponseDTO(
                "Devolución procesada con éxito",
                material.getCodigo(),
                socio.getNombre(),
                multaFinal
        );
    }
}
