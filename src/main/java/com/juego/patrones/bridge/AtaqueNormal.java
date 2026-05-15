package com.juego.patrones.bridge;

import com.juego.patrones.strategy.EstrategiaAtaque;
import java.util.Random;

public class AtaqueNormal implements EstrategiaAtaque {
    private static final int MIN = 10, MAX = 30;
    private final Random random;

    public AtaqueNormal()              { this.random = new Random(); }
    public AtaqueNormal(Random random) { this.random = random; }

    @Override public int    ejecutarAtaque()      { return random.nextInt(MAX - MIN + 1) + MIN; }
    @Override public String getNombreEstrategia() { return "Ataque Normal"; }
}
