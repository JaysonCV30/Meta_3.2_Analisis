package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public class ArcoElfico implements Arma {
    @Override 
    public int getDaño() { 
        return 35; 
    }
    
    @Override 
    public String getNombre() { 
        return "Arco largo elfico"; 
    }
    
    @Override 
    public void usar(Personaje p, Personaje o) { 
        System.out.println(p.getNombre() + " dispara una flecha precisa..."); 
    }
}
