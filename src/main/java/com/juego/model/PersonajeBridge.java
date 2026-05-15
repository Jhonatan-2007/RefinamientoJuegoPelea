package com.juego.model;

import com.juego.patrones.strategy.EstrategiaAtaque;

public abstract class PersonajeBridge {
    protected String nombre;
    protected int puntosDeVida;
    protected EstrategiaAtaque estrategia;

    public PersonajeBridge(String nombre, EstrategiaAtaque estrategia) {
        this.nombre = nombre;
        this.puntosDeVida = 100;
        this.estrategia = estrategia;
    }

    public void atacar(PersonajeBridge oponente) {
        int dano = estrategia.ejecutarAtaque();
        oponente.recibirDano(dano);
        System.out.printf("  %s usa '%s' → %d daño%n",
                nombre, estrategia.getNombreEstrategia(), dano);
    }

    public void setEstrategia(EstrategiaAtaque estrategia) { this.estrategia = estrategia; }
    public EstrategiaAtaque getEstrategia()                { return estrategia; }

    public void recibirDano(int dano) {
        if (dano < 0) return;
        this.puntosDeVida = Math.max(0, puntosDeVida - dano);
    }

    public boolean estaVivo()        { return puntosDeVida > 0; }
    public String  getNombre()       { return nombre; }
    public int     getPuntosDeVida() { return puntosDeVida; }

    public abstract void presentarse();
}
