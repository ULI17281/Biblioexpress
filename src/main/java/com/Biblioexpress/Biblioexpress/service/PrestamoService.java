package com.Biblioexpress.Biblioexpress.service;

import com.Biblioexpress.Biblioexpress.dto.DevolucionRequest;
import com.Biblioexpress.Biblioexpress.dto.OperacionResponse;
import com.Biblioexpress.Biblioexpress.dto.PrestamoRequest;
import com.Biblioexpress.Biblioexpress.model.Libro;
import com.Biblioexpress.Biblioexpress.model.Material;
import com.Biblioexpress.Biblioexpress.model.Revista;
import com.Biblioexpress.Biblioexpress.model.Socio;
import com.Biblioexpress.Biblioexpress.model.SocioPremium;
import com.Biblioexpress.Biblioexpress.model.SocioRegular;
import com.Biblioexpress.Biblioexpress.strategy.MultaCampania;
import com.Biblioexpress.Biblioexpress.strategy.MultaFinDeSemana;
import com.Biblioexpress.Biblioexpress.strategy.MultaNormal;
import com.Biblioexpress.Biblioexpress.strategy.MultaStrategy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.stereotype.Service;

@Service
public class PrestamoService {

    private final Map<String, Material> materialesPorCodigo = new HashMap<>();
    private final Map<Integer, Socio> sociosPorId = new HashMap<>();
    private final Map<String, Integer> prestamosActivos = new HashMap<>();
    private final Map<String, MultaStrategy> estrategias = new HashMap<>();

    public PrestamoService() {
        materialesPorCodigo.put("MAT-1", new Libro("MAT-1", "Clean Code", true, "Robert C. Martin"));
        materialesPorCodigo.put("MAT-2", new Libro("MAT-2", "Spring Boot en Accion", true, "Craig Walls"));
        materialesPorCodigo.put("MAT-3", new Revista("MAT-3", "National Geographic", true, 204));

        sociosPorId.put(1, new SocioRegular(1, "Ana Perez"));
        sociosPorId.put(2, new SocioPremium(2, "Juan Gomez"));

        estrategias.put("normal", new MultaNormal());
        estrategias.put("campania", new MultaCampania());
        estrategias.put("findesemana", new MultaFinDeSemana());
    }

    public List<Material> obtenerDisponibles() {
        List<Material> disponibles = new ArrayList<>();
        for (Material material : materialesPorCodigo.values()) {
            if (material.isDisponible()) {
                disponibles.add(material);
            }
        }
        return disponibles;
    }

    public OperacionResponse prestar(PrestamoRequest request) {
        if (request == null || request.getCodigoMaterial() == null || request.getCodigoMaterial().isBlank()) {
            return new OperacionResponse(false, "Codigo de material obligatorio", 0.0);
        }

        Material material = materialesPorCodigo.get(request.getCodigoMaterial());
        if (material == null) {
            return new OperacionResponse(false, "Material inexistente", 0.0);
        }

        if (!material.isDisponible()) {
            return new OperacionResponse(false, "Material no disponible", 0.0);
        }

        Socio socio = sociosPorId.get(request.getIdSocio());
        if (socio == null) {
            return new OperacionResponse(false, "Socio inexistente", 0.0);
        }

        material.setDisponible(false);
        prestamosActivos.put(material.getCodigo(), socio.getId());
        return new OperacionResponse(true, "Prestamo realizado con exito", 0.0);
    }

    public OperacionResponse devolver(DevolucionRequest request) {
        if (request == null || request.getCodigoMaterial() == null || request.getCodigoMaterial().isBlank()) {
            return new OperacionResponse(false, "Codigo de material obligatorio", 0.0);
        }

        Material material = materialesPorCodigo.get(request.getCodigoMaterial());
        if (material == null) {
            return new OperacionResponse(false, "Material inexistente", 0.0);
        }

        Socio socio = sociosPorId.get(request.getIdSocio());
        if (socio == null) {
            return new OperacionResponse(false, "Socio inexistente", 0.0);
        }

        String claveEstrategia = request.getTipoMulta() == null
                ? "normal"
                : request.getTipoMulta().trim().toLowerCase();
        MultaStrategy estrategia = estrategias.getOrDefault(claveEstrategia, new MultaNormal());

        double multaBase = estrategia.calcular(Math.max(0, request.getDiasAtraso()));
        double multaFinal = socio.aplicarBeneficio(multaBase);

        material.setDisponible(true);
        prestamosActivos.remove(material.getCodigo());

        return new OperacionResponse(true, "Devolucion registrada", multaFinal);
    }

    public List<String> depurarDuplicados(List<String> dnis) {
        List<String> resultado = new ArrayList<>();
        if (dnis == null || dnis.isEmpty()) {
            return resultado;
        }

        Set<String> vistos = new HashSet<>();
        for (String dni : dnis) {
            if (dni != null && !dni.isBlank()) {
                String limpio = dni.trim();
                if (vistos.add(limpio)) {
                    resultado.add(limpio);
                }
            }
        }
        return resultado;
    }
}