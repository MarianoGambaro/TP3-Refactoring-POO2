package oop2.tp3.ejercicio1;

public abstract class TipoDeLibro {
    abstract double calcularCosto(int dias);

    int calcularPuntosExtra(int puntos, int diasAlquilados){
        puntos++;
        return puntos;
    }


}
