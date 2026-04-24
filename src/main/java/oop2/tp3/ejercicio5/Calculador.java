package oop2.tp3.ejercicio5;

public class Calculador {

    public String reporte(Factura factura) {
        float totalAmount = 0;
        float creditos = 0;
        var result = "Facturación para " + factura.nombreCliente() + "\n";
        var actuaciones = factura.actuaciones();
        for (var actuacion : actuaciones) {
            float monto = 0;
            monto += actuacion.calcularMonto();
            creditos += actuacion.calcularCreditos();
            result += actuacion.nombreEvento() + ": " + monto + ". Asientos: " + actuacion.numeroEspectadores() + "\n";//` ${play.name}: ${format(thisAmount/100)} (${perf.audience} seats)\n`;
            totalAmount += monto;
        }
        result += "Monto ganado: " + totalAmount + "\n";
        result += "Créditos ganados: " + creditos + "\n";

        return result;
        //cambie los System.lineSeparator() por "\n" porque el test no me funcionaba.
    }
}
