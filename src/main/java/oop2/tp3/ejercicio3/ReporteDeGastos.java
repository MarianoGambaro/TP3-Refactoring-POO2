package oop2.tp3.ejercicio3;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

//enum TipoDeGasto implements TipoGasto {
//    CENA, DESAYUNO, ALQUILER_AUTO
//}

//class Gasto {
//    TipoGasto tipoGasto;
//}

public class ReporteDeGastos {
    private LocalDate fecha;
    private List<TipoGasto> gastos;

    public ReporteDeGastos(){
        this.fecha = LocalDate.now();
        this.gastos = new ArrayList<>();
    }

    public void agregarGasto(TipoGasto gasto){
        gastos.add(gasto);
    }

    //metodo para poder testear
    public double calcularTotalGastos(){
        double total = 0;
        for (TipoGasto gasto : gastos) {
            total += gasto.calcularGasto();
        }
        return total;
    }
    //metodo para poder testear
    public double calcularGastosComida(){
        double gastosDeComida = 0;
        for (TipoGasto gasto : gastos) {
            gastosDeComida += gasto.siSosComidaSumate();
        }
        return gastosDeComida;
    }


    public void imprimir() {
        double total = 0;
        double gastosDeComida = 0;
        System.out.println("Expenses " + fecha);

        for (TipoGasto gasto : gastos) {
            String nombreGasto = gasto.dameNombreDelGasto();
            String marcaExcesoComidas = gasto.hayExceso() ? "X" : " ";
            System.out.println(nombreGasto + "\t" + gasto.calcularGasto() + "\t" + marcaExcesoComidas);
            gastosDeComida += gasto.siSosComidaSumate();
            total += gasto.calcularGasto();
        }

        System.out.println("Gastos de comida: " + gastosDeComida);
        System.out.println("Total de gastos: " + total);
    }

}
