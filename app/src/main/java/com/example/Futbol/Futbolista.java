package com.example.Futbol;

public class Futbolista extends IntegranteSeleccion {

    private String posicion;

    public Futbolista(String nombre, int edad, String posicion) {
        super(nombre, edad);
        this.posicion = posicion;
    }

    public String getPosicion() {
        return posicion;
    }

    public void entrenar() {
        System.out.println(nombre + " esta entrenando como " + posicion + ".");
    }

    public void jugarPartido() {
        System.out.println(nombre + " esta jugando un partido.");
    }

    public void descansar() {
        System.out.println(nombre + " esta descansando despues del partido.");
    }

    @Override
    public void concentrarse() {
        System.out.println(nombre + " se concentra siguiendo la rutina de futbolista.");
    }

    @Override
    public void viajar() {
        System.out.println(nombre + " viaja con el equipo para el proximo partido.");
    }
}
