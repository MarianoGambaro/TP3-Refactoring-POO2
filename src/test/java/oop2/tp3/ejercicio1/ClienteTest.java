package oop2.tp3.ejercicio1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void alquilaLibroRegularPorTresDias(){
        //Set up
        Libro libroRegular = new Libro("Proyecto Hail Mary", new LibroRegular());
        CopiaLibro copia = new CopiaLibro(libroRegular);
        Cliente cliente = new Cliente("Emanuel");
        Alquiler alquilerRegular = new Alquiler(copia, 3);

        //ejecucion
        cliente.alquilar(alquilerRegular);
        cliente.calcularDeudaYPuntosObtenidos();

        //verificacion
        assertEquals(3.5, cliente.calcularDeudaYPuntosObtenidos()[0]);
        assertEquals(1, cliente.calcularDeudaYPuntosObtenidos()[1]);
    }

    @Test
    void alquilaNuevoLanzamientoPorMasDeDosDias(){
        //Set up
        Libro libroNuevoLanzamiento = new Libro("Game of Thrones 6", new LibroNuevoLanzamiento());
        CopiaLibro copia = new CopiaLibro(libroNuevoLanzamiento);
        Cliente cliente = new Cliente("Emanuel");
        Alquiler alquilerRegular = new Alquiler(copia, 3);

        //ejecucion
        cliente.alquilar(alquilerRegular);
        cliente.calcularDeudaYPuntosObtenidos();

        //verificacion
        assertEquals(9.0, cliente.calcularDeudaYPuntosObtenidos()[0]);
        assertEquals(2, cliente.calcularDeudaYPuntosObtenidos()[1]);
    }

    @Test
    void alquilaLibroInfantilMasDeTresDias(){
        //Set up
        Libro libroInfantil = new Libro("Toy Story", new LibroInfantil());
        CopiaLibro copia = new CopiaLibro(libroInfantil);
        Cliente cliente = new Cliente("Emanuel");
        Alquiler alquilerRegular = new Alquiler(copia, 4);

        //ejecucion
        cliente.alquilar(alquilerRegular);
        cliente.calcularDeudaYPuntosObtenidos();

        //verificacion
        assertEquals(3.0, cliente.calcularDeudaYPuntosObtenidos()[0]);
        assertEquals(1, cliente.calcularDeudaYPuntosObtenidos()[1]);
    }

}