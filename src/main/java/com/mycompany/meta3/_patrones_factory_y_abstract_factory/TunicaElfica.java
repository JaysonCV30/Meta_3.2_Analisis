package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public class TunicaElfica implements Armadura {
    @Override 
    public int getDefensa() { 
        return 15; 
    }
    
    @Override 
    public String getNombre() { 
        return "Tunica de hojas de arbol"; 
    }
    
    @Override 
    public void proteger(Personaje p, int daño) { 
        System.out.println("La tunica magica desvia parte del ataque."); 
    }
}
