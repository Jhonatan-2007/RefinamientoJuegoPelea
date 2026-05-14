package com.juego.patrones.factory;

import com.juego.model.Guerrero;
import com.juego.model.Mago;
import com.juego.model.PersonajeBridge;
import com.juego.patrones.bridge.AtaqueFuerte;
import com.juego.patrones.bridge.AtaqueMagico;
import com.juego.patrones.bridge.AtaqueNormal;

public class PersonajeFactory {

    public enum TipoPersonaje { GUERRERO, MAGO, GUERRERO_ELITE }

    public static PersonajeBridge crear(TipoPersonaje tipo, String nombre) {
        return switch (tipo) {
            case GUERRERO       -> new Guerrero(nombre, new AtaqueNormal());
            case MAGO           -> new Mago(nombre,    new AtaqueMagico());
            case GUERRERO_ELITE -> new Guerrero(nombre, new AtaqueFuerte());
        };
    }

    public static PersonajeBridge crear(String tipo, String nombre) {
        return switch (tipo.toLowerCase()) {
            case "guerrero"       -> crear(TipoPersonaje.GUERRERO,       nombre);
            case "mago"           -> crear(TipoPersonaje.MAGO,           nombre);
            case "guerrero_elite" -> crear(TipoPersonaje.GUERRERO_ELITE, nombre);
            default -> throw new IllegalArgumentException("Tipo desconocido: " + tipo);
        };
    }
}
