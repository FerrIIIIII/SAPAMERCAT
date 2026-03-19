package Producte.Textil;

import Producte.Producte;
public class Textil extends Producte {
    private String composicio;

    public String getComposicio() {
        return composicio;
    }

    public void setComposicio(String composicio) {
        this.composicio = composicio;
    }

    public Textil(int preu, String nom, int codiDeBarres, String composicio){
        super(preu, nom, codiDeBarres);
        this.composicio = composicio;
    }
}
