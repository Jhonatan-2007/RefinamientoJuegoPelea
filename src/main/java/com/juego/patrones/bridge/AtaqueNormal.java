package com.juego.patrones.bridge;

import java.util.Random;

/** PATRÓN BRIDGE – Concrete Implementor. Daño entre 10 y 30. */
public class AtaqueNormal implements EstrategiaAtaque {
    private static final int MIN = 10, MAX = 30;
    private final Random random;

    public AtaqueNormal()              { this.random = new Random(); }
    public AtaqueNormal(Random random) { this.random = random; }

    @Override public int    ejecutarAtaque()      { return random.nextInt(MAX - MIN + 1) + MIN; }
    @Override public String getNombreEstrategia() { return "Ataque Normal"; }
}
