package com.mycompany.meta3._patrones_factory_y_abstract_factory;

import java.util.concurrent.ThreadLocalRandom;

public class Arquero extends PersonajeBase {
    public Arquero(String nombre) {
        super(nombre, ThreadLocalRandom.current().nextInt(70, 91)); // Punteria 70-90
    }
    
    @Override public String getClasePersonaje() { 
        return "Arquero"; 
    }
    
    @Override public String getNombreAtributo() { 
        return "Punteria"; 
    }
}
