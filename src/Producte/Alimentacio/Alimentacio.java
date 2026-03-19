package Producte.Alimentacio;

import Producte.Producte;
public class Alimentacio extends Producte {
    private int dataCaducitat;

    public int getDataCaducitat() {
        return dataCaducitat;
    }

    public void setDataCaducitat(int dataCaducitat) {
        this.dataCaducitat = dataCaducitat;
    }

    public Alimentacio (int preu, String nom, int codiDeBarres, int dataCaducitat){
        super (preu, nom, codiDeBarres);
        this.dataCaducitat = dataCaducitat;
    }
}
