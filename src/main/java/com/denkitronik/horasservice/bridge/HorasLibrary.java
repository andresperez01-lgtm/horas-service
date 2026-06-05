package com.denkitronik.horasservice.bridge;

import com.sun.jna.Library;
import com.sun.jna.Native;

public interface HorasLibrary extends Library {

    HorasLibrary INSTANCE =
            Native.load("horas", HorasLibrary.class);

    double calcularHoras(int tareas, double promedio);

    double calcularCosto(double horas, double tarifa);

    double calcularCostoModulos(

        int simpleCantidad,
        double simpleCosto,

        int medioCantidad,
        double medioCosto,

        int complejoCantidad,
        double complejoCosto
);
double calcularEsfuerzo(
        double kloc,
        double a,
        double b
);

double calcularTiempo(
        double esfuerzo,
        double c,
        double d
);

double calcularPersonal(
        double esfuerzo,
        double tiempo
);
}

