public class Main {
    public static void main(String[] args){

        Auteur ayoub=new Auteur("ayoub","bouba");
        Auteur hugo =new Auteur("hugo","bouba");
        Livre v =new Livre("react",2100,ayoub);
        Roman v1 =new Roman("js",100,hugo,ayoub);
        Livre v2 =new Livre("java",2100,hugo);
        Roman v3 =new Roman("python",822,ayoub);

        Bibliotheque bib=new Bibliotheque("biblio");
        bib.ajouterDocument(v);
        bib.ajouterDocument(v1);
        bib.ajouterDocument(v2);
        bib.ajouterDocument(v3);
        System.out.println("-------------");
        bib.ouvragesDeLeAuteur(ayoub);
    }
}
