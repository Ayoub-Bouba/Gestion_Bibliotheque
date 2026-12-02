public class Roman extends Document {
    private int nbPage;
    private static int nbRoman=0;
    Roman(String titre, int nbPage, Auteur... lesAt){
        super(++nbRoman,titre,lesAt);
        this.nbPage=nbPage;
    }
    public int getNbPage(){
        return nbPage;
    }
    public String toString(){
        return "titre : "+titre +" , code :" +super.getCode()+" , nbPage : "+nbPage;
    }
}
