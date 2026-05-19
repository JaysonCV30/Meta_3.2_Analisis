package com.mycompany.meta3._patrones_factory_y_abstract_factory;


public abstract class PersonajeBase implements Personaje {
    protected String nombre;
    protected int nivel = 1;
    protected int vida = 100;
    protected int atributoBase;
    protected int bonusAtributo = 0;
    protected Arma armaEquipada;
    protected Armadura armaduraEquipada;

    public PersonajeBase(String nombre, int atributoBase) {
        this.nombre = nombre;
        this.atributoBase = atributoBase;
    }

    @Override public String getNombre() { return nombre; }
    @Override public int getNivel() { return nivel; }
    @Override public int getVida() { return vida; }
    
    @Override
    public void recibirDaño(int daño) {
        int dañoFinal = daño;
        if (armaduraEquipada != null) {
            System.out.print("Tu " + armaduraEquipada.getNombre() + " absorbe daño. ");
            dañoFinal -= armaduraEquipada.getDefensa();
            if (dañoFinal < 0) dañoFinal = 0;
        }
        this.vida -= dañoFinal;
        System.out.println(nombre + " recibe " + dañoFinal + " de daño. Vida restante: " + vida);
    }

    @Override
    public void atacar(Personaje objetivo) {
        int dañoAtaque = getPoderTotal();
        if (armaEquipada != null) {
            armaEquipada.usar(this, objetivo);
            dañoAtaque += armaEquipada.getDaño();
        } else {
            System.out.println(nombre + " ataca con los puños.");
        }
        System.out.println("¡Golpe critico! " + objetivo.getNombre() + " recibe " + dañoAtaque + " de daño.");
        objetivo.recibirDaño(dañoAtaque);
    }

    @Override public void subirNivel() { this.nivel++; }
    @Override public void equiparArma(Arma arma) { this.armaEquipada = arma; }
    @Override public void equiparArmadura(Armadura armadura) { this.armaduraEquipada = armadura; }
    @Override public void aplicarBonus(int cantidadBonus) { this.bonusAtributo = cantidadBonus; }
    @Override public int getAtributoBase() { return atributoBase; }
    @Override public int getBonus() { return bonusAtributo; }
    @Override public int getPoderTotal() { return atributoBase + bonusAtributo; }

    @Override
    public void mostrarInfo() {
        System.out.println(nombre + " el " + getClasePersonaje() + " - Nivel " + nivel + " | Vida: " + vida + " | " + getNombreAtributo() + ": " + getAtributoBase());
    }
}
