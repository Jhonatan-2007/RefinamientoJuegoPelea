package com.juego.model;

import com.juego.patrones.bridge.AtaqueMagico;
import com.juego.patrones.strategy.EstrategiaAtaque;

public class Mago extends PersonajeBridge {
    public Mago(String nombre)                     { super(nombre, new AtaqueMagico()); }
    public Mago(String nombre, EstrategiaAtaque e) { super(nombre, e); }

    @Override
    public void presentarse() {
        System.out.println("Soy el mago " + nombre + " [HP: " + puntosDeVida + "]");
    }
}
