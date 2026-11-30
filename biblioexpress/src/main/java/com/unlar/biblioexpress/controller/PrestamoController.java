package com.unlar.biblioexpress.controller;

import com.unlar.biblioexpress.dto.*;
import com.unlar.biblioexpress.service.PrestamoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prestamos")
@RequiredArgsConstructor
public class PrestamoController {

    private final PrestamoService prestamoService;

    @PostMapping("/prestar")
    public ResponseEntity<PrestamoResponseDTO> prestar(@RequestBody PrestamoRequestDTO request) {
        return ResponseEntity.ok(prestamoService.prestar(request));
    }

    @PostMapping("/devolver")
    public ResponseEntity<PrestamoResponseDTO> devolver(@RequestBody DevolucionRequestDTO request) {
        return ResponseEntity.ok(prestamoService.devolver(request));
    }
}
