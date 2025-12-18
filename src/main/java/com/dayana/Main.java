package com.dayana;

import com.dayana.relevos.dominio.Equipo;

public class Main {
    public static void main(String[] args) {
        System.out.println("La gran carrera comienzaaaaaaa");

        Equipo equipoRojo = new Equipo("EquipoRojo");
        Equipo equipoAzul = new Equipo("EquipoAzul");

        equipoRojo.comenzarCarrera();
        equipoAzul.comenzarCarrera();

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        String mensajeFinal = "La carrera ha terminado. :)";
        System.out.println(mensajeFinal);

        String ganador = Math.random() < 0.5 ? "Equipo Rojo" : "Equipo Azul";

        System.out.println("El ganador es: " + ganador);
    }

}