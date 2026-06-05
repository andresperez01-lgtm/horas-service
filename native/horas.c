#include <math.h>
#include "horas.h"

double calcularHoras(int tareas, double promedio) {
    return tareas * promedio;
}

double calcularCosto(double horas, double tarifa) {
    return horas * tarifa;
}

double calcularCostoModulos(

    int simpleCantidad,
    double simpleCosto,

    int medioCantidad,
    double medioCosto,

    int complejoCantidad,
    double complejoCosto
) {

    double totalSimple =
        simpleCantidad * simpleCosto;

    double totalMedio =
        medioCantidad * medioCosto;

    double totalComplejo =
        complejoCantidad * complejoCosto;

    return
        totalSimple +
        totalMedio +
        totalComplejo;
}
double calcularEsfuerzo(
    double kloc,
    double a,
    double b
) {
    return a * pow(kloc, b);
}

double calcularTiempo(
    double esfuerzo,
    double c,
    double d
) {
    return c * pow(esfuerzo, d);
}

double calcularPersonal(
    double esfuerzo,
    double tiempo
) {
    return esfuerzo / tiempo;
}
