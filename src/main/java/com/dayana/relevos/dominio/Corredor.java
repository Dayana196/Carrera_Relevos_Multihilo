package com.dayana.relevos.dominio;

import java.util.Random;


public class Corredor implements Runnable {
    private String nombre;

    public Corredor(String nombre, Corredor anterior){
        this.nombre = nombre;
    }

    @Override
    public void run(){
        try {
            System.out.println(this.nombre + " recibe el testigo y comienza a correr.");

            int tiempoCarrera = new Random().nextInt(2000) + 1000;
            Thread.sleep(tiempoCarrera);

            System.out.println(this.nombre + " termino su tramo y pasa el testigo.");
        } catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
