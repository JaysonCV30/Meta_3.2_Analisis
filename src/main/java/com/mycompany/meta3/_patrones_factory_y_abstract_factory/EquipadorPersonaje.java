package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public class EquipadorPersonaje {
    public void equipar(Personaje personaje, FabricaEquipamiento fabrica) {
        Arma arma = fabrica.crearArma();
        Armadura armadura = fabrica.crearArmadura();

        personaje.equiparArma(arma);
        personaje.equiparArmadura(armadura);
        personaje.aplicarBonus(fabrica.getValorBonus());

        System.out.println("\n--- EQUIPAMIENTO OBTENIDO ---");
        System.out.println("Arma: " + arma.getNombre() + " (Daño: " + arma.getDaño() + ")");
        System.out.println("Armadura: " + armadura.getNombre() + " (Defensa: " + armadura.getDefensa() + ")");
        
        System.out.println("\n--- " + personaje.getNombre() + " EQUIPADO ---");
        System.out.println("Vida: " + personaje.getVida() + " | " + personaje.getNombreAtributo() + ": " + 
                           personaje.getPoderTotal() + " (" + personaje.getAtributoBase() + " + " + personaje.getBonus() + ")");
        System.out.println("Daño de ataque base total: " + (arma.getDaño() + personaje.getPoderTotal()) + 
                           " (" + arma.getDaño() + " + " + personaje.getPoderTotal() + ")");
    }
}
