package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public class ArmaduraVikinga implements Armadura{
    @Override public int getDefensa() { 
        return 30; 
    }
    
    @Override 
    public String getNombre() { 
        return "Armadura de cuero y metal"; 
    }
    
    @Override 
    public void proteger(Personaje p, int daño) { 
        System.out.println("El cuero y metal resisten el impacto."); 
    }
}
