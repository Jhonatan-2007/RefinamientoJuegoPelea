package com.juego.patrones.bridge;

import com.juego.patrones.strategy.EstrategiaAtaque;
import java.util.Random;

public class AtaqueFuerte implements EstrategiaAtaque {
    private static final int MIN = 25, MAX = 50;
    private final Random random;

    public AtaqueFuerte()              { this.random = new Random(); }
    public AtaqueFuerte(Random random) { this.random = random; }

    @Override public int    ejecutarAtaque()      { return random.nextInt(MAX - MIN + 1) + MIN; }
    @Override public String getNombreEstrategia() { return "Ataque Fuerte"; }
}
