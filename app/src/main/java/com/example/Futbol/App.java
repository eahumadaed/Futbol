package com.example.Futbol;

public class App {
    public static void main(String[] args) {

        IntegranteSeleccion futbolista = new Futbolista("Vidal", 22, "Centrocampista");
        IntegranteSeleccion entrenador = new Entrenador("Medel", 63, 20);
        IntegranteSeleccion masajista = new Masajista("Sanchez", 45, "Fisioterapia deportiva");

        // Polimorfismo: todos como IntegranteSeleccion
        IntegranteSeleccion[] integrantes = { futbolista, entrenador, masajista };

        System.out.println("=== CONVOCATORIA Y VIAJE ===");
        for (IntegranteSeleccion integrante : integrantes) {
            integrante.concentrarse();  // Se ejecuta la versión de cada subclase
            integrante.viajar();
            System.out.println("-------------------------");
        }

        // Métodos específicos (downcasting)
        System.out.println("=== ACCIONES ESPECIFICAS ===");
        ((Futbolista) futbolista).entrenar();
        ((Futbolista) futbolista).jugarPartido();
        ((Futbolista) futbolista).descansar();

        ((Entrenador) entrenador).planificarEntrenamiento();
        ((Entrenador) entrenador).dirigirPartido();

        ((Masajista) masajista).darMasaje();
        ((Masajista) masajista).atenderLesion();
    }
}
