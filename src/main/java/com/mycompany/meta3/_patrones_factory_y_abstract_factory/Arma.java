package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public interface Arma {
    int getDaño();
    String getNombre();
    void usar(Personaje portador, Personaje objetivo);
}
