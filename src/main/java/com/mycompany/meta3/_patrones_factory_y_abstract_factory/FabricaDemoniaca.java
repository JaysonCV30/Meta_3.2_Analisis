package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public class FabricaDemoniaca implements FabricaEquipamiento {
    @Override 
    public Arma crearArma() { 
        return new EspadaDemoniaca(); 
    }
    
    @Override 
    public Armadura crearArmadura() { 
        return new ArmaduraDemoniaca(); 
    }
    
    @Override 
    public String getTematica() { 
        return "Demoniaco"; 
    }
    
    @Override 
    public String getBonusDescripcion() { 
        return "+25 Daño magico"; 
    }
    
    @Override 
    public int getValorBonus() { 
        return 25; 
    }
}
