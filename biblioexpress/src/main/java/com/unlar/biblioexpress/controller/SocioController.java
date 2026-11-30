package com.unlar.biblioexpress.controller;

import com.unlar.biblioexpress.dto.SocioRequestDTO;
import com.unlar.biblioexpress.service.SocioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/socios")
@RequiredArgsConstructor
public class SocioController {

    private final SocioService socioService;

    @PostMapping("/depurar-duplicados")
    public ResponseEntity<List<String>> depurarDuplicados(@RequestBody List<SocioRequestDTO> socios) {
        return ResponseEntity.ok(socioService.depurarSociosDuplicados(socios));
    }
}
