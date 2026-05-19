package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public class Enemigo extends PersonajeBase {
    public Enemigo(String nombre) { 
        super(nombre, 10); this.vida = 60; 
    }
    
    @Override 
    public String getClasePersonaje() { 
        return "Monstruo"; 
    }
    
    @Override public String getNombreAtributo() { 
        return "Poder"; 
    }
}
