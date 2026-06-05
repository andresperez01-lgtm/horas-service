package com.denkitronik.horasservice.delivery.rest;

import com.denkitronik.horasservice.service.HorasService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/horas")
public class HorasController {

    private final HorasService service;

    public HorasController(HorasService service) {
        this.service = service;
    }

    @GetMapping("/calcular")
    public Map<String, Object> calcular(
            @RequestParam int tareas,
            @RequestParam double promedio,
            @RequestParam double tarifa
    ) {

        return service.calcular(
                tareas,
                promedio,
                tarifa
        );
    }
   
@GetMapping("/costo-modulos")
public Map<String, Object> costoModulos(

        @RequestParam int simpleCantidad,
        @RequestParam double simpleCosto,

        @RequestParam int medioCantidad,
        @RequestParam double medioCosto,

        @RequestParam int complejoCantidad,
        @RequestParam double complejoCosto
) {

    return service.calcularCostoModulos(

            simpleCantidad,
            simpleCosto,

            medioCantidad,
            medioCosto,

            complejoCantidad,
            complejoCosto
    );
}

@GetMapping("/cocomo")
public Map<String, Object> cocomo(

        @RequestParam double kloc,
        @RequestParam String tipo
) {

    return service.calcularCocomo(
            kloc,
            tipo
    );
}
}

