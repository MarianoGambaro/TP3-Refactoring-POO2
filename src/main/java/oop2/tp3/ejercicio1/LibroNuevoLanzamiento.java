package oop2.tp3.ejercicio1;

public class LibroNuevoLanzamiento extends TipoDeLibro{

    public static final int PRECIO_BASE_NUEVO_LANZAMIENTO = 3;
    @Override
    double calcularCosto(int diasAlquilados) {
        return PRECIO_BASE_NUEVO_LANZAMIENTO * diasAlquilados;
    }


    @Override
    int calcularPuntosExtra(int puntos, int diasAlquilados) {
        if(diasAlquilados > 1 ){
            puntos += 2;
        }
        return puntos;
    }
}
