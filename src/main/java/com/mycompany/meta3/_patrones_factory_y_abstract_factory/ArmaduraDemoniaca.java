package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public class ArmaduraDemoniaca implements Armadura {
    @Override 
    public int getDefensa() { 
        return 50; 
    }
    
    @Override 
    public String getNombre() { 
        return "Armadura de escamas de dragon"; 
    }
    
    @Override 
    public void proteger(Personaje p, int daño) { 
        System.out.println("Las escamas repelen el ataque oscuro."); 
    }
}
