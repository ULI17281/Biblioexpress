package com.Biblioexpress.Biblioexpress.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Biblioexpress.Biblioexpress.dto.DevolucionRequest;
import com.Biblioexpress.Biblioexpress.dto.OperacionResponse;
import com.Biblioexpress.Biblioexpress.dto.PrestamoRequest;
import com.Biblioexpress.Biblioexpress.service.PrestamoService;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping("/prestar")
    public OperacionResponse prestar(@RequestBody PrestamoRequest request) {
        return prestamoService.prestar(request);
    }

    @PostMapping("/devolver")
    public OperacionResponse devolver(@RequestBody DevolucionRequest request) {
        return prestamoService.devolver(request);
    }
}