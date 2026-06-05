package com.denkitronik.horasservice.service;

import com.denkitronik.horasservice.bridge.HorasLibrary;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class HorasService {

    private final HorasLibrary lib =
            HorasLibrary.INSTANCE;

    public Map<String, Object> calcular(
            int tareas,
            double promedio,
            double tarifa
    ) {

        double horas =
                lib.calcularHoras(tareas, promedio);

        double costo =
                lib.calcularCosto(horas, tarifa);

        return Map.of(
                "tareas", tareas,
                "promedio", promedio,
                "tarifa", tarifa,
                "totalHoras", horas,
                "costoTotal", costo
        );
    }

    public Map<String, Object> calcularCostoModulos(

            int simpleCantidad,
            double simpleCosto,

            int medioCantidad,
            double medioCosto,

            int complejoCantidad,
            double complejoCosto
    ) {

        double total = lib.calcularCostoModulos(

                simpleCantidad,
                simpleCosto,

                medioCantidad,
                medioCosto,

                complejoCantidad,
                complejoCosto
        );

        int totalModulos =
                simpleCantidad +
                medioCantidad +
                complejoCantidad;

        return Map.of(

                "metodo", "Costos por Modulo",

                "simpleCantidad", simpleCantidad,
                "simpleCosto", simpleCosto,

                "medioCantidad", medioCantidad,
                "medioCosto", medioCosto,

                "complejoCantidad", complejoCantidad,
                "complejoCosto", complejoCosto,

                "totalModulos", totalModulos,

                "costoTotal", total
        );
    }

public Map<String, Object> calcularCocomo(
        double kloc,
        String tipo
) {

    double a = 0;
    double b = 0;
    double c = 0;
    double d = 0;

    switch (tipo.toLowerCase()) {

        case "organico":
            a = 2.4;
            b = 1.05;
            c = 2.5;
            d = 0.38;
            break;

        case "semiacoplado":
            a = 3.0;
            b = 1.12;
            c = 2.5;
            d = 0.35;
            break;

        case "empotrado":
            a = 3.6;
            b = 1.20;
            c = 2.5;
            d = 0.32;
            break;
    }

    double esfuerzo =
            lib.calcularEsfuerzo(kloc, a, b);

    double tiempo =
            lib.calcularTiempo(esfuerzo, c, d);

    double personal =
            lib.calcularPersonal(esfuerzo, tiempo);

    return Map.of(

            "metodo", "COCOMO Basico",

            "tipo", tipo,

            "kloc", kloc,

            "esfuerzo", esfuerzo,

            "tiempo", tiempo,

            "personal", personal,

            "a", a,
            "b", b,
            "c", c,
            "d", d
    );
}
}
