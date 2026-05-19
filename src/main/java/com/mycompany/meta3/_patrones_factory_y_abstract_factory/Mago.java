package com.mycompany.meta3._patrones_factory_y_abstract_factory;

import java.util.concurrent.ThreadLocalRandom;

public class Mago extends PersonajeBase {
    public Mago(String nombre) {
        super(nombre, ThreadLocalRandom.current().nextInt(50, 101)); // Mana 50-100
    }
    
    @Override 
    public String getClasePersonaje() { 
        return "Mago"; 
    }
    
    @Override 
    public String getNombreAtributo() { 
        return "Mana"; 
    }
}
