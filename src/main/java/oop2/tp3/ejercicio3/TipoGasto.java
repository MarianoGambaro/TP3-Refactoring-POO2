package oop2.tp3.ejercicio3;

public abstract class TipoGasto {

    private double monto;

    public TipoGasto(double monto){
        this.monto = monto;
    }

    public double calcularGasto(){
        return monto;
    }

    public double siSosComidaSumate(){
        return 0;
    }

    public boolean hayExceso(){
        return false;
    }

    public abstract String dameNombreDelGasto();
}
