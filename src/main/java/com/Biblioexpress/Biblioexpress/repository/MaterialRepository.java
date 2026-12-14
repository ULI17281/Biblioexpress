package com.Biblioexpress.Biblioexpress.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.Biblioexpress.Biblioexpress.model.Libro;
import com.Biblioexpress.Biblioexpress.model.Material;
import com.Biblioexpress.Biblioexpress.model.Revista;
import com.Biblioexpress.Biblioexpress.model.Socio;
import com.Biblioexpress.Biblioexpress.model.SocioPremium;
import com.Biblioexpress.Biblioexpress.model.SocioRegular;

@Repository
public class MaterialRepository {
    private final Map<String, Material> materiales = new HashMap<>();
    private final Map<Integer, Socio> socios = new HashMap<>();

    public MaterialRepository() {
        materiales.put("MAT-1", new Libro("MAT-1", "Clean Code", true, "Robert C. Martin"));
        materiales.put("MAT-2", new Libro("MAT-2", "Spring Boot en Accion", true, "Craig Walls"));
        materiales.put("MAT-3", new Revista("MAT-3", "National Geographic", true, 204));

        socios.put(1, new SocioRegular(1, "Ana"));
        socios.put(2, new SocioPremium(2, "Luis"));
    }

    public Optional<Material> buscarMaterial(String codigo) {
        return Optional.ofNullable(materiales.get(codigo));
    }

    public List<Material> buscarDisponibles() {
        List<Material> res = new ArrayList<>();
        for (Material m : materiales.values()) {
            if (m.isDisponible()) res.add(m);
        }
        return res;
    }

    public Optional<Socio> buscarSocio(int id) {
        return Optional.ofNullable(socios.get(id));
    }
}