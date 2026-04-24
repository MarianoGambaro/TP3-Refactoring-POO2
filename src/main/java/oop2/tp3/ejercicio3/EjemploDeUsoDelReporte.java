package oop2.tp3.ejercicio3;

import java.util.List;

public class EjemploDeUsoDelReporte {
    public static void main(String[] args) {
        var g1 = new GastoDesayuno(3000);
        var g2 = new GastoAlquilerVehiculo(4000);
        var g3 = new GastoCena(6000);
        //g1.tipoGasto = TipoDeGasto.DESAYUNO;
        //g1.monto =1000;
        var reporte = new ReporteDeGastos();
        reporte.agregarGasto(g1);
        reporte.agregarGasto(g2);
        reporte.agregarGasto(g3);
        reporte.imprimir();
    }
}
