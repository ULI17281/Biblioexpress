package com.Biblioexpress.Biblioexpress.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Biblioexpress.Biblioexpress.dto.DepurarDnisRequest;
import com.Biblioexpress.Biblioexpress.service.PrestamoService;

@RestController
@RequestMapping("/api/socios")
public class SocioController {

    private final PrestamoService prestamoService;

    public SocioController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping("/depurar-duplicados")
    public List<String> depurarDuplicados(@RequestBody DepurarDnisRequest request) {
        return prestamoService.depurarDuplicados(request.getDnis());
    }
}