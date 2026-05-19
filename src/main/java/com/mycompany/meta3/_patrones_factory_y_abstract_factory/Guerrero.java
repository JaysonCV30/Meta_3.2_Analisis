package com.mycompany.meta3._patrones_factory_y_abstract_factory;

import java.util.concurrent.ThreadLocalRandom;
        
public class Guerrero extends PersonajeBase {
    public Guerrero(String nombre) {
        // Fuerza entre 15 y 20
        super(nombre, ThreadLocalRandom.current().nextInt(15, 21)); 
    }
    
    @Override 
    public String getClasePersonaje() { 
        return "Guerrero"; 
    }
    
    @Override 
    public String getNombreAtributo() { 
        return "Fuerza"; 
    }
}
