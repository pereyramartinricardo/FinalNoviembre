package com.unlar.biblioexpress.service;

import com.unlar.biblioexpress.dto.SocioRequestDTO;
import com.unlar.biblioexpress.model.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class SocioService {

    public List<String> depurarSociosDuplicados(List<SocioRequestDTO> sociosEntrada) {
        Set<Socio> sociosUnicos = new HashSet<>();
        List<String> dnisUnicos = new ArrayList<>();

        for (SocioRequestDTO dto : sociosEntrada) {
            if (dto.getDni() == null || dto.getDni().isBlank()) {
                continue;
            }
            Socio socio = dto.isPremium()
                    ? new SocioPremium(dto.getId(), dto.getNombre(), dto.getDni().trim())
                    : new SocioRegular(dto.getId(), dto.getNombre(), dto.getDni().trim());

            if (sociosUnicos.add(socio)) {
                dnisUnicos.add(socio.getDni());
            }
        }
        return dnisUnicos;
    }
}
