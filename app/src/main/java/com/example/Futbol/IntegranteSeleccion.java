package com.example.Futbol;

public abstract class IntegranteSeleccion {

    protected String nombre;
    protected int edad;

    public IntegranteSeleccion(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void concentrarse() {
        System.out.println(nombre + " se esta concentrando con la seleccion.");
    }

    public void viajar() {
        System.out.println(nombre + " esta viajando con la seleccion.");
    }
}
