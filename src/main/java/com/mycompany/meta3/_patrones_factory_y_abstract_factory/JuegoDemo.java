package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public class JuegoDemo {
    public static void main(String[] args) {
        System.out.println("=== GUILD QUEST STUDIOS - CREADOR DE PERSONAJES ===\n");
        MenuJugador menu = new MenuJugador();

        // 1. Mostrar menú y 2. Crear personaje (Factory Method)
        FabricaPersonajes fabricaPersonaje = menu.seleccionarClase();
        String nombre = menu.pedirNombre();
        Personaje jugador = fabricaPersonaje.crearPersonaje(nombre);

        System.out.println("\n--- Personaje CREADO ---");
        jugador.mostrarInfo();

        // 3. Mostrar menú y 4. Crear fábrica de equipamiento (Abstract Factory)
        FabricaEquipamiento fabricaEquipamiento = menu.seleccionarTematica();

        // 5. Equipar al personaje y 6. Mostrar estadísticas
        EquipadorPersonaje equipador = new EquipadorPersonaje();
        equipador.equipar(jugador, fabricaEquipamiento);

        // 7. Simular combate
        System.out.println("\n¡COMBATE DE PRUEBA!");
        Personaje goblin = new Enemigo("Goblin");
        
        System.out.println(jugador.getNombre() + " ataca a un " + goblin.getNombre() + "...");
        jugador.atacar(goblin);
        
        if(goblin.getVida() <= 0){
            System.out.println(goblin.getNombre() + " ha sido derrotado.");
        }
    }
}
