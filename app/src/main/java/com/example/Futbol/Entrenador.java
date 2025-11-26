package com.example.Futbol;

public class Entrenador extends IntegranteSeleccion {

    private int aniosExperiencia;

    public Entrenador(String nombre, int edad, int aniosExperiencia) {
        super(nombre, edad);
        this.aniosExperiencia = aniosExperiencia;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void planificarEntrenamiento() {
        System.out.println(nombre + " esta planificando el entrenamiento.");
    }

    public void dirigirPartido() {
        System.out.println(nombre + " esta dirigiendo el partido desde la banda.");
    }

    @Override
    public void concentrarse() {
        System.out.println(nombre + " se concentra revisando la tactica del partido.");
    }
}
