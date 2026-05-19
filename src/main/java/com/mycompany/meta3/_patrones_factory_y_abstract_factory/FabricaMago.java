package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public class FabricaMago implements FabricaPersonajes {
    @Override 
    public Personaje crearPersonaje(String nombre) { 
        return new Mago(nombre); 
    }
}
