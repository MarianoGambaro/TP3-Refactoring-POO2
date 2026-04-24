package oop2.tp3.ejercicio5;

public class Comedia extends Actuacion{

    private static final float MONTO_BASE = 30000;

    public Comedia(String nombreEvento, int numeroEspectadores) {
        super(nombreEvento, numeroEspectadores);
    }

    @Override
    public float calcularMonto() {
        float monto = MONTO_BASE;
        if (this.numeroEspectadores() > 20) {
            monto += 10000 + 500 * (this.numeroEspectadores() - 20);
        }
        monto += 300 * this.numeroEspectadores();
        return monto;

    }

    @Override
    public float calcularCreditos() {
        float creditos = 0;
        creditos += Math.max(this.numeroEspectadores() - 30, 0);
        creditos += (float) Math.floor(this.numeroEspectadores() / 5.0);
        return creditos;
    }

}
