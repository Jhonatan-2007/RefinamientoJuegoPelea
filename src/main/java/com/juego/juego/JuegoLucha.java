package com.juego.juego;

import com.juego.model.Guerrero;
import com.juego.model.PersonajeBridge;
import com.juego.patrones.bridge.AtaqueFuerte;
import com.juego.patrones.factory.PersonajeFactory;
import java.util.Scanner;

public class JuegoLucha {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== JUEGO DE LUCHA – Bridge + Factory ===\n");

        PersonajeBridge p1 = crearPersonaje(sc, 1);
        PersonajeBridge p2 = crearPersonaje(sc, 2);

        System.out.println("\n¡QUE COMIENCE EL COMBATE!");
        p1.presentarse();
        p2.presentarse();
        System.out.println("------------------------------------------");

        int turno = 1;
        while (p1.estaVivo() && p2.estaVivo()) {
            System.out.println("\n── Turno " + turno + " ──");

            if (turno == 3 && p1 instanceof Guerrero) {
                System.out.println("  [" + p1.getNombre() + " activa MODO BERSERK]");
                p1.setEstrategia(new AtaqueFuerte());
            }

            p1.atacar(p2);
            if (p2.estaVivo()) p2.atacar(p1);

            System.out.printf("  [%s: %d HP] vs [%s: %d HP]%n",
                    p1.getNombre(), p1.getPuntosDeVida(),
                    p2.getNombre(), p2.getPuntosDeVida());
            turno++;
        }

        System.out.println("\n==========================================");
        System.out.println("Ganador: " + (p1.estaVivo() ? p1.getNombre() : p2.getNombre()));
        System.out.println("==========================================");
        sc.close();
    }

    private static PersonajeBridge crearPersonaje(Scanner sc, int num) {
        System.out.print("Nombre del Personaje " + num + ": ");
        String nombre = sc.nextLine();
        System.out.println("Clase: 1. Guerrero  2. Mago  3. Guerrero Elite");
        int op = sc.nextInt(); sc.nextLine();
        String tipo = switch (op) {
            case 2  -> "mago";
            case 3  -> "guerrero_elite";
            default -> "guerrero";
        };
        return PersonajeFactory.crear(tipo, nombre);
    }
}
