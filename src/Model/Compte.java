package Model;

public class Compte {
    private  String numero;
    private double solde;
    private int proprietaire_id;
    public Compte(String numero,double solde,int proprietaire_id){
        this.numero =  numero;
        this.solde =solde;
        this.proprietaire_id = proprietaire_id;

    }

    public String getNumero() {
        return numero;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public int getId_proprietaire() {
        return proprietaire_id;
    }

    public String toString(){
        return  numero +" " + solde + " " +proprietaire_id;
    }
}
