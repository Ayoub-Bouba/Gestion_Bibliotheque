public abstract class Document {
    private int code;
    protected String titre;
    private static final int maxAt=5;
    private Auteur[] lesAt;
    Document(int code,String titre,Auteur... lesAt){
        this.code=code;
        this.titre=titre;
        this.lesAt=lesAt;
    }
    public void setCode(int code){
        this.code=code;
    }
    public int getCode(){
        return code;
    }

    public String getTitre() {
        return titre;
    }

    public Auteur[] getLesAt() {
        return lesAt;
    }

}
