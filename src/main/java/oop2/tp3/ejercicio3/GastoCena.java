package oop2.tp3.ejercicio3;

public class GastoCena extends TipoGasto{

    public static final String CENA = "Cena";
    public static final int MONTO_DE_EXCESO = 5000;

    public GastoCena(double monto) {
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
        return CENA;
    }
}
