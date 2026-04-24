package oop2.tp3.ejercicio4;

import org.jdbi.v3.core.Jdbi;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonaRepositoryTest {

    @Test
    public void buscarPorNombre(){
        Jdbi jdbi = Jdbi.create("jdbc:hsqldb:mem;create=true");
        new SetUpDatabase(jdbi).setUp();
        var repo = new PersonaRepository(jdbi);
        var personas = repo.buscarPorNombre("Vla");

        assertEquals("Vladimir", personas.getFirst().nombre());
        assertEquals("Varkov", personas.getFirst().apellido());
    }

    @Test
    public void buscarPorId(){
        Jdbi jdbi = Jdbi.create("jdbc:hsqldb:mem;create=true");
        new SetUpDatabase(jdbi).setUp();
        var repo = new PersonaRepository(jdbi);
        var persona = repo.buscarId(1L);

        String nombre = persona.map(Persona::nombre).orElse(null);
        String apellido = persona.map(Persona::apellido).orElse(null);
        assertEquals("José", nombre);
        assertEquals("Laurenti", apellido);
    }
}