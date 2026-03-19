package Producte.Electronica;

import Producte.Producte;

public class Electronica extends Producte {

    private int garantia;

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        this.garantia = garantia;
    }

    public Electronica (int preu, String nom, int codidebarres, int garantia){
        super(preu, nom, codidebarres);
        this.garantia = garantia;

    }

}
