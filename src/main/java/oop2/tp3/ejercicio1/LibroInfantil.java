package oop2.tp3.ejercicio1;

public class LibroInfantil extends TipoDeLibro{

    public static final double PRECIO_BASE_INFANTILES = 1.5;
    public static final int MINIMO_DE_DIAS_ALQUILER = 3;

    @Override
    double calcularCosto(int diasAlquilados) {
        double monto = PRECIO_BASE_INFANTILES;
        if(superaDiasMinimosDeAlquiler(diasAlquilados, MINIMO_DE_DIAS_ALQUILER)){
            monto += (diasAlquilados - MINIMO_DE_DIAS_ALQUILER) * PRECIO_BASE_INFANTILES;
        }
        return monto;
    }

    private static boolean superaDiasMinimosDeAlquiler(int diasAlquiler, int diasMinimos) {
        return diasAlquiler > diasMinimos;
    }
}
