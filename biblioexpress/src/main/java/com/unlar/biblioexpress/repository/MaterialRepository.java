package com.unlar.biblioexpress.repository;

import com.unlar.biblioexpress.model.Material;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class MaterialRepository {
    private final Map<String, Material> materiales = new HashMap<>();

    public void guardar(Material material) {
        materiales.put(material.getCodigo(), material);
    }

    public Optional<Material> buscarPorCodigo(String codigo) {
        return Optional.ofNullable(materiales.get(codigo));
    }

    public Collection<Material> obtenerTodos() {
        return materiales.values();
    }
}
