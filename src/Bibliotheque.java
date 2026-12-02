public class Bibliotheque {
    private String nom ;
    private final int capacite = 60 ;
    private final static int maxDoc=10;
    private Document[] lesDoc=new Document[maxDoc];
    private static int nbDoc=0;
    Bibliotheque(String nom){
        this.nom =nom ;
    }
    public void ajouterDocument(Document d){
        if(nbDoc <maxDoc){
            this.lesDoc[nbDoc++]=d;
        }
    }
    public void afficherLesDocuments(){
        for(int i=0;i<nbDoc;i++){
            System.out.println(lesDoc[i]);
        }
    }
    public void afficherLesRomans(){
        for(int i=0;i<nbDoc;i++){
            if(lesDoc[i].getClass().getName().equals("Roman")){
                System.out.println(lesDoc[i].toString());
            }
        }
    }
    public void chercherLivreTitre(String titre){
        for (Document d : lesDoc){
            if(d instanceof Livre && d.getTitre().equals(titre)){
                    System.out.println(d);
            }
        }
    }
    public void ouvragesDeLeAuteur(Auteur at){
        for(int i=0;i<nbDoc;i++){
            for(Auteur aut : lesDoc[i].getLesAt()){
                if(aut !=null && aut.equals(at))
                    System.out.println(lesDoc[i]);
            }
        }
    }
}
