package Producte;

public class Producte {

    private int preu;
    private String nom;
    public int codiDeBarres;

    public Producte (int preu, String nom, int codiDeBarres){
        this.preu =preu;
        this.nom = nom;
        this.codiDeBarres = codiDeBarres;
    }

    public int getPreu() {
        return preu;
    }

    public void setPreu(int preu) {
        this.preu = preu;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getCodiDeBarres() {
        return codiDeBarres;
    }

    public void setCodiDeBarres(int codiDeBarres) {
        this.codiDeBarres = codiDeBarres;
    }


}
