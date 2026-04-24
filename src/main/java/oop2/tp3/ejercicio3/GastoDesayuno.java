package oop2.tp3.ejercicio3;

public class GastoDesayuno extends TipoGasto{

    public static final String DESAYUNO = "Desayuno";
    public static final int MONTO_DE_EXCESO = 1000;

    public GastoDesayuno(double monto) {
        super(monto);
    }

    @Override
    public double siSosComidaSumate(){
        return calcularGasto();
    }

    @Override
    public boolean hayExceso() {
        return calcularGasto() > MONTO_DE_EXCESO;
    }

    @Override
    public String dameNombreDelGasto(){
        return DESAYUNO;
    }
}
