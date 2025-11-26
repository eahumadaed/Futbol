package com.example.Futbol;

public class Masajista extends IntegranteSeleccion {

    private String especialidad;

    public Masajista(String nombre, int edad, String especialidad) {
        super(nombre, edad);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void darMasaje() {
        System.out.println(nombre + " esta dando un masaje (" + especialidad + ").");
    }

    public void atenderLesion() {
        System.out.println(nombre + " esta atendiendo una lesion.");
    }

    @Override
    public void viajar() {
        System.out.println(nombre + " viaja con el equipo para asistir a los jugadores.");
    }
}
