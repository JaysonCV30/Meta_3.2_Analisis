package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public class FabricaElfica implements FabricaEquipamiento {
    @Override 
    public Arma crearArma() { 
        return new ArcoElfico(); 
    }
    
    @Override 
    public Armadura crearArmadura() { 
        return new TunicaElfica(); 
    }
    
    @Override 
    public String getTematica() { 
        return "Elfico"; 
    }
    
    @Override 
    public String getBonusDescripcion() { 
        return "+20 Punteria"; 
    }
    
    @Override 
    public int getValorBonus() { 
        return 20; 
    }
}
