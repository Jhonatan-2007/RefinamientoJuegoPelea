package com.juego.patrones;

import com.juego.model.*;
import com.juego.patrones.bridge.*;
import com.juego.patrones.factory.PersonajeFactory;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de PersonajeFactory")
class PersonajeFactoryTest {

    @Test @DisplayName("Factory crea Guerrero con AtaqueNormal")
    void testCrearGuerrero() {
        PersonajeBridge p = PersonajeFactory.crear(PersonajeFactory.TipoPersonaje.GUERRERO, "Ares");
        assertInstanceOf(Guerrero.class, p);
        assertInstanceOf(AtaqueNormal.class, p.getEstrategia());
        assertEquals("Ares", p.getNombre());
    }

    @Test @DisplayName("Factory crea Mago con AtaqueMagico")
    void testCrearMago() {
        PersonajeBridge p = PersonajeFactory.crear(PersonajeFactory.TipoPersonaje.MAGO, "Merlin");
        assertInstanceOf(Mago.class, p);
        assertInstanceOf(AtaqueMagico.class, p.getEstrategia());
    }

    @Test @DisplayName("Factory crea Guerrero Elite con AtaqueFuerte")
    void testCrearGuerreroElite() {
        PersonajeBridge p = PersonajeFactory.crear(PersonajeFactory.TipoPersonaje.GUERRERO_ELITE, "Hercules");
        assertInstanceOf(Guerrero.class, p);
        assertInstanceOf(AtaqueFuerte.class, p.getEstrategia());
    }

    @Test @DisplayName("Factory por String funciona correctamente")
    void testCrearPorString() {
        assertInstanceOf(Guerrero.class, PersonajeFactory.crear("guerrero", "Aragorn"));
        assertInstanceOf(Mago.class,    PersonajeFactory.crear("mago",     "Saruman"));
    }

    @Test @DisplayName("Factory lanza excepción con tipo desconocido")
    void testTipoInvalidoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> PersonajeFactory.crear("dragon", "Smaug"));
    }

    @Test @DisplayName("Todos los personajes inician con 100 HP")
    void testHpInicial() {
        assertEquals(100, PersonajeFactory.crear("mago",     "A").getPuntosDeVida());
        assertEquals(100, PersonajeFactory.crear("guerrero", "B").getPuntosDeVida());
    }
}
