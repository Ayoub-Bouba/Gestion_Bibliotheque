public class Livre extends Document {
    private static int nbLivre=0;
    private double prix;
    Livre(String titre , double prix,Auteur... lesAt){
        super(++nbLivre,titre,lesAt);
        this.prix=prix;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix=prix;
    }

    public String toString(){
        return "titre : "+ titre + " , code :"+getCode() + " , prix :"+prix;
    }

}
