package oop2.tp3.ejercicio5;

public class Drama extends Actuacion{

    private static final float MONTO_BASE = 40000;

    public Drama(String nombreEvento, int numeroEspectadores) {
        super(nombreEvento, numeroEspectadores);
    }

    @Override
    public float calcularMonto() {
        float monto = MONTO_BASE;
        if (this.numeroEspectadores() > 30) {
            monto += 1000 * (this.numeroEspectadores() - 30);
        }
        return monto;
    }

//    @Override
//    public float calcularCreditos() {
//        float creditos = 0;
//        creditos += Math.max(this.numeroEspectadores() - 30, 0);
//        return creditos;
//    }
}
