package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public class FabricaVikingo implements FabricaEquipamiento {
    @Override 
    public Arma crearArma() { 
        return new HachaVikinga(); 
    }
    
    @Override 
    public Armadura crearArmadura() { 
        return new ArmaduraVikinga(); 
    }
    
    @Override 
    public String getTematica() { 
        return "Vikingo"; 
    }
    
    @Override 
    public String getBonusDescripcion() { 
        return "+15 Fuerza"; 
    }
    
    @Override 
    public int getValorBonus() { 
        return 15; 
    }
}
