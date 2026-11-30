package com.unlar.biblioexpress.controller;

import com.unlar.biblioexpress.dto.MaterialResponseDTO;
import com.unlar.biblioexpress.service.MaterialService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/materiales")
@RequiredArgsConstructor
public class MaterialController {

    private final MaterialService materialService;

    @GetMapping("/disponibles")
    public ResponseEntity<List<MaterialResponseDTO>> obtenerDisponibles() {
        return ResponseEntity.ok(materialService.listarDisponibles());
    }
}
