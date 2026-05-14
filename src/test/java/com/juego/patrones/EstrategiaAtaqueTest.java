package com.juego.patrones;

import com.juego.patrones.bridge.*;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de Estrategias de Ataque")
class EstrategiaAtaqueTest {

    @Test @DisplayName("AtaqueNormal tiene nombre correcto")
    void testNombreNormal() { assertEquals("Ataque Normal", new AtaqueNormal().getNombreEstrategia()); }

    @RepeatedTest(20) @DisplayName("AtaqueNormal siempre entre 10 y 30")
    void testRangoNormal() {
        int d = new AtaqueNormal().ejecutarAtaque();
        assertTrue(d >= 10 && d <= 30, "Fuera de rango [10,30]: " + d);
    }

    @Test @DisplayName("AtaqueFuerte tiene nombre correcto")
    void testNombreFuerte() { assertEquals("Ataque Fuerte", new AtaqueFuerte().getNombreEstrategia()); }

    @RepeatedTest(20) @DisplayName("AtaqueFuerte siempre entre 25 y 50")
    void testRangoFuerte() {
        int d = new AtaqueFuerte().ejecutarAtaque();
        assertTrue(d >= 25 && d <= 50, "Fuera de rango [25,50]: " + d);
    }

    @Test @DisplayName("AtaqueMagico tiene nombre correcto")
    void testNombreMagico() { assertEquals("Ataque Mágico", new AtaqueMagico().getNombreEstrategia()); }

    @RepeatedTest(20) @DisplayName("AtaqueMagico siempre entre 5 y 45")
    void testRangoMagico() {
        int d = new AtaqueMagico().ejecutarAtaque();
        assertTrue(d >= 5 && d <= 45, "Fuera de rango [5,45]: " + d);
    }
}
