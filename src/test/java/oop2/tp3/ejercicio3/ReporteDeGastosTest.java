package oop2.tp3.ejercicio3;

import org.junit.jupiter.api.Test;
import org.testng.IReporter;

import static org.junit.jupiter.api.Assertions.*;

class ReporteDeGastosTest {

    @Test
    public void reporteDeGastosSoloComida(){
        //set up
        var g1 = new GastoDesayuno(2000);
        var g2 = new GastoCena(3000);

        ReporteDeGastos reporteDeGastos = new ReporteDeGastos();
        reporteDeGastos.agregarGasto(g1);
        reporteDeGastos.agregarGasto(g2);
        //verif
        assertEquals(5000, reporteDeGastos.calcularGastosComida());
        assertEquals(5000, reporteDeGastos.calcularTotalGastos());
    }

    @Test
    public void reporteDeGastoSoloAlquilerVehiculo(){
        //setup
        var g1 = new GastoAlquilerVehiculo(3500);
        var g2 = new GastoAlquilerVehiculo(3000);

        ReporteDeGastos reporteDeGastos = new ReporteDeGastos();
        reporteDeGastos.agregarGasto(g1);
        reporteDeGastos.agregarGasto(g2);
        //verif
        assertEquals(6500, reporteDeGastos.calcularTotalGastos());
        assertEquals(0, reporteDeGastos.calcularGastosComida());
    }

    @Test
    public void reporteDeGastoAlquilerYComida(){
        //setup
        var g1 = new GastoAlquilerVehiculo(5000);
        var g2 = new GastoDesayuno(1400);
        var g3 = new GastoCena(2300);

        ReporteDeGastos reporteDeGastos = new ReporteDeGastos();
        reporteDeGastos.agregarGasto(g1);
        reporteDeGastos.agregarGasto(g2);
        reporteDeGastos.agregarGasto(g3);

        //verif
        assertEquals(8700, reporteDeGastos.calcularTotalGastos());
        assertEquals(3700, reporteDeGastos.calcularGastosComida());
    }
}