package com.juego.patrones.bridge;

import com.juego.patrones.strategy.EstrategiaAtaque;
import java.util.Random;

public class AtaqueMagico implements EstrategiaAtaque {
    private static final int MIN = 5, MAX = 45;
    private final Random random;

    public AtaqueMagico()              { this.random = new Random(); }
    public AtaqueMagico(Random random) { this.random = random; }

    @Override public int    ejecutarAtaque()      { return random.nextInt(MAX - MIN + 1) + MIN; }
    @Override public String getNombreEstrategia() { return "Ataque Mágico"; }
}
