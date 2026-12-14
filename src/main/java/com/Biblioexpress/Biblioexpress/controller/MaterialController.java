package com.Biblioexpress.Biblioexpress.controller;

import com.Biblioexpress.Biblioexpress.model.Material;
import com.Biblioexpress.Biblioexpress.service.PrestamoService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/materiales")
public class MaterialController {

    private final PrestamoService prestamoService;

    public MaterialController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @GetMapping("/disponibles")
    public List<Material> disponibles() {
        return prestamoService.obtenerDisponibles();
    }
}