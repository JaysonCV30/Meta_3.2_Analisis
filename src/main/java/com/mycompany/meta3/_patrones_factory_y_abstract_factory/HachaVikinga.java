package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public class HachaVikinga implements Arma{
    @Override 
    public int getDaño() { 
        return 45; 
    }
    
    @Override 
    public String getNombre() { 
        return "Hacha de dos manos"; 
    }
    
    @Override 
    public void usar(Personaje p, Personaje o) { 
        System.out.println(p.getNombre() + " balancea violentamente su Hacha..."); 
    }
}
