package com.mycompany.meta3._patrones_factory_y_abstract_factory;

import java.util.Scanner;

public class MenuJugador {
    private Scanner scanner = new Scanner(System.in);

    public FabricaPersonajes seleccionarClase() {
        System.out.println("Selecciona tu clase:");
        System.out.println("1. Guerrero (Fuerza bruta)");
        System.out.println("2. Mago (Poder arcano)");
        System.out.println("3. Arquero (Precision letal)");
        System.out.print("Opcion: ");
        int opcion = scanner.nextInt();
        scanner.nextLine(); 

        switch (opcion) {
            case 1: 
                return new FabricaGuerrero();
            case 2: 
                return new FabricaMago();
            case 3: 
                return new FabricaArquero();
            default: 
                System.out.println("Opcion no valida. Seleccionando Guerrero por defecto.");
                return new FabricaGuerrero();
        }
    }

    public String pedirNombre() {
        System.out.print("\nIngresa el nombre de tu personaje: ");
        return scanner.nextLine();
    }

    public FabricaEquipamiento seleccionarTematica() {
        System.out.println("\nSelecciona tu estilo de equipamiento:");
        System.out.println("1. Vikingo (+15 Fuerza)");
        System.out.println("2. Elfico (+20 Punteria)");
        System.out.println("3. Demoniaco (+25 Daño magico)");
        System.out.print("Opcion: ");
        int opcion = scanner.nextInt();

        switch (opcion) {
            case 1: 
                return new FabricaVikingo();
            case 2: 
                return new FabricaElfica();
            case 3: 
                return new FabricaDemoniaca();
            default: 
                return new FabricaVikingo();
        }
    }
}
