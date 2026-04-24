package oop2.tp3.ejercicio1;

public class Libro {
    public static final int INFANTILES = 2;
    public static final int REGULARES = 0;
    public static final int NUEVO_LANZAMIENTO = 1;
    private String nombre;
    private TipoDeLibro tipoLibro;

    public Libro(String nombre, TipoDeLibro tipoLibro) {
        this.nombre = nombre;
        this.tipoLibro = tipoLibro;
    }

    double calcularMonto(int dias){
        return tipoLibro.calcularCosto(dias);
    }

    int calcularPuntos(int puntos, int diasAlquilados){
        return tipoLibro.calcularPuntosExtra(puntos,diasAlquilados);
    }

    public String nombre() {
        return nombre;
    }
}