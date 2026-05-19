package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public class FabricaArquero implements FabricaPersonajes {
    @Override 
    public Personaje crearPersonaje(String nombre) { 
        return new Arquero(nombre); 
    }
}
