package com.unlar.biblioexpress.repository;

import com.unlar.biblioexpress.model.Socio;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class SocioRepository {
    private final Map<Integer, Socio> socios = new HashMap<>();

    public void guardar(Socio socio) {
        socios.put(socio.getId(), socio);
    }

    public Optional<Socio> buscarPorId(int id) {
        return Optional.ofNullable(socios.get(id));
    }
}
