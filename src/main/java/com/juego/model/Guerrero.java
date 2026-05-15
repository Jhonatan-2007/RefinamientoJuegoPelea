package com.juego.model;

import com.juego.patrones.bridge.AtaqueNormal;
import com.juego.patrones.strategy.EstrategiaAtaque;

public class Guerrero extends PersonajeBridge {
    public Guerrero(String nombre)                     { super(nombre, new AtaqueNormal()); }
    public Guerrero(String nombre, EstrategiaAtaque e) { super(nombre, e); }

    @Override
    public void presentarse() {
        System.out.println("Soy el guerrero " + nombre + " [HP: " + puntosDeVida + "]");
    }
}
