package oop2.tp3.ejercicio3;

public class GastoAlquilerVehiculo extends TipoGasto{

    public static final String ALQUILER_DE_VEHICULO = "Alquiler de Vehiculo";

    public GastoAlquilerVehiculo (double monto){
        super(monto);
    }

    @Override
    public String dameNombreDelGasto(){
        return ALQUILER_DE_VEHICULO;
    }

}
