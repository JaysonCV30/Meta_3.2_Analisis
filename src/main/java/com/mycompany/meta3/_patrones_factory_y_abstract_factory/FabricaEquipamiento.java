package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public interface FabricaEquipamiento {
    Arma crearArma();
    Armadura crearArmadura();
    String getTematica();
    String getBonusDescripcion();
    int getValorBonus(); 
}
