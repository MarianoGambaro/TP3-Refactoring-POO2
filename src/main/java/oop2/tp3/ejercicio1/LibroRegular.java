package oop2.tp3.ejercicio1;

public class LibroRegular extends TipoDeLibro {

    public static final int PRECIO_BASE_REGULARES = 2;
    public static final int MINIMO_DE_DIAS_ALQUILER = 2;
    public static final Double PRECIO_SUPERANDO_MINIMO_ALQUILER = 1.5;

    @Override
    double calcularCosto(int diasAlquilados) {
        double monto = PRECIO_BASE_REGULARES;
        if (superaDiasMinimosDeAlquiler(diasAlquilados, MINIMO_DE_DIAS_ALQUILER)){
            monto += (diasAlquilados - MINIMO_DE_DIAS_ALQUILER) * PRECIO_SUPERANDO_MINIMO_ALQUILER;
        }
        return monto;
    }

    private static boolean superaDiasMinimosDeAlquiler(int diasAlquiler, int diasMinimos) {
        return diasAlquiler > diasMinimos;
    }
}
