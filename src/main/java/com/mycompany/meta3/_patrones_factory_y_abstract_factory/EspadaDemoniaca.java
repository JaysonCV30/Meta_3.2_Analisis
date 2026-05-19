package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public class EspadaDemoniaca implements Arma {
    @Override 
    public int getDaño() { 
        return 60; 
    }
    
    @Override 
    public String getNombre() { 
        return "Espada de fuego infernal"; 
    }
    
    @Override 
    public void usar(Personaje p, Personaje o) { 
        System.out.println(p.getNombre() + " desata llamas infernales con su espada..."); 
    }
}
