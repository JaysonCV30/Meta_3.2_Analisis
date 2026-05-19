package com.mycompany.meta3._patrones_factory_y_abstract_factory;

public interface Personaje {
    String getNombre();
    int getNivel();
    int getVida();
    void recibirDaño(int daño);
    void atacar(Personaje objetivo);
    void subirNivel();
    String getClasePersonaje();
    void mostrarInfo();
    
    // Métodos adicionales para el equipamiento 
    void equiparArma(Arma arma);
    void equiparArmadura(Armadura armadura);
    void aplicarBonus(int cantidadBonus);
    
    // Métodos para estadísticas
    String getNombreAtributo();
    int getAtributoBase();
    int getBonus();
    int getPoderTotal();
}
