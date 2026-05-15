package com.juego.model;

import com.juego.patrones.bridge.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.juego.patrones.strategy.EstrategiaAtaque;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Tests de PersonajeBridge")
class PersonajeBridgeTest {

    private Guerrero guerrero;
    private Mago mago;

    @Mock
    private EstrategiaAtaque estrategiaMock;

    @BeforeEach
    void setUp() {
        guerrero = new Guerrero("Thor");
        mago     = new Mago("Gandalf");
    }

    @Test @DisplayName("Guerrero inicia con 100 HP y nombre correcto")
    void testCreacionGuerrero() {
        assertEquals("Thor", guerrero.getNombre());
        assertEquals(100, guerrero.getPuntosDeVida());
        assertTrue(guerrero.estaVivo());
    }

    @Test @DisplayName("Mago inicia con 100 HP y nombre correcto")
    void testCreacionMago() {
        assertEquals("Gandalf", mago.getNombre());
        assertEquals(100, mago.getPuntosDeVida());
        assertTrue(mago.estaVivo());
    }

    @Test @DisplayName("Guerrero usa AtaqueNormal por defecto")
    void testGuerreroEstrategiaDefault() {
        assertInstanceOf(AtaqueNormal.class, guerrero.getEstrategia());
    }

    @Test @DisplayName("Mago usa AtaqueMagico por defecto")
    void testMagoEstrategiaDefault() {
        assertInstanceOf(AtaqueMagico.class, mago.getEstrategia());
    }

    @Test @DisplayName("HP se reduce correctamente")
    void testRecibirDano() {
        guerrero.recibirDano(30);
        assertEquals(70, guerrero.getPuntosDeVida());
    }

    @Test @DisplayName("HP no puede bajar de cero")
    void testHpNoNegativo() {
        guerrero.recibirDano(150);
        assertEquals(0, guerrero.getPuntosDeVida());
        assertFalse(guerrero.estaVivo());
    }

    @Test @DisplayName("Daño negativo no modifica HP")
    void testDanoNegativoIgnorado() {
        guerrero.recibirDano(-10);
        assertEquals(100, guerrero.getPuntosDeVida());
    }

    @Test @DisplayName("Daño exacto al HP deja personaje muerto")
    void testDanoExactoMata() {
        guerrero.recibirDano(100);
        assertEquals(0, guerrero.getPuntosDeVida());
        assertFalse(guerrero.estaVivo());
    }

    @Test @DisplayName("atacar() delega al implementor verificado con Mockito")
    void testAtaqueDelegaAlImplementor() {
        when(estrategiaMock.ejecutarAtaque()).thenReturn(25);
        when(estrategiaMock.getNombreEstrategia()).thenReturn("Mock");
        Guerrero atacante = new Guerrero("Atacante", estrategiaMock);
        atacante.atacar(mago);
        verify(estrategiaMock, times(1)).ejecutarAtaque();
        assertEquals(75, mago.getPuntosDeVida());
    }

    @Test @DisplayName("atacar() aplica exactamente el daño retornado")
    void testDanoExactoAplicado() {
        when(estrategiaMock.ejecutarAtaque()).thenReturn(40);
        when(estrategiaMock.getNombreEstrategia()).thenReturn("Mock");
        new Guerrero("X", estrategiaMock).atacar(guerrero);
        assertEquals(60, guerrero.getPuntosDeVida());
    }

    @Test @DisplayName("setEstrategia cambia implementor en runtime")
    void testCambioEstrategiaRuntime() {
        assertInstanceOf(AtaqueNormal.class, guerrero.getEstrategia());
        guerrero.setEstrategia(new AtaqueFuerte());
        assertInstanceOf(AtaqueFuerte.class, guerrero.getEstrategia());
    }

    @Test @DisplayName("Tras cambio de estrategia el daño refleja la nueva impl")
    void testDanoTrasCambioEstrategia() {
        when(estrategiaMock.ejecutarAtaque()).thenReturn(45);
        when(estrategiaMock.getNombreEstrategia()).thenReturn("Elite");
        guerrero.setEstrategia(estrategiaMock);
        guerrero.atacar(mago);
        assertEquals(55, mago.getPuntosDeVida());
        verify(estrategiaMock).ejecutarAtaque();
    }
}
