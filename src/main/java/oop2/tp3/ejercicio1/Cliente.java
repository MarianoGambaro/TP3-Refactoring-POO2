package oop2.tp3.ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
//    public static final double PRECIO_POR_DIA = 1.5;
//    public static final int PRECIO_BASE_REGULARES = 2;
//    public static final double PRECIO_BASE_INFANTILES = 1.5;
//    public static final int PRECIO_BASE_NUEVO_LANZAMIENTO = 3;

    private List<Alquiler> alquileres = new ArrayList<Alquiler>();
    private String name;

    public Cliente(String nombre) {
        this.name = nombre;
    }

    public Object[] calcularDeudaYPuntosObtenidos() {
        Object[] resultado = new Object[2];
        double total = 0;
        int puntosAlquilerFrecuente = 0;
        for (Alquiler alquiler : alquileres) {
            total += alquiler.calcularMonto();
            puntosAlquilerFrecuente += alquiler.calcularPuntos(puntosAlquilerFrecuente );
        }
        resultado[0] = total;
        resultado[1] = puntosAlquilerFrecuente;
        return resultado;
    }

    public void alquilar(Alquiler rental) {
        alquileres.add(rental);
    }
}