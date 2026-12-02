public class Auteur {
    private String nom;
    private String prenom;
    Auteur(String nom,String prenom){
        this.nom=nom;
        this.prenom=prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getPrenom() {
        return prenom;
    }
    public String toString(){
        return "nom :"+nom + " , prenom : "+prenom;
    }
    public boolean equals(Object o){
        if(this==o) return true ;
        if(!(o instanceof Auteur)) return false;
        Auteur at=(Auteur) o;
        return this.nom==at.nom && this.prenom==at.prenom;
    }
}
