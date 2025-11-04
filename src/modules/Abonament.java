package modules;

public class Abonament {
    String  tip;
    int durata;
    Integer pret;
    Boolean stare;

    public  Abonament(){
        this.tip="Standard";
        this.durata=6;
        this.pret=300;
        this.stare=false;
    }
    public Abonament(String tip, int durata, Integer pret, Boolean stare){
        this.tip=tip;
        this.durata=durata;
        this.pret=pret;
        this.stare=stare;
    }
    public String getTip(){return tip;}
    public void setTip(String tip){this.tip=tip;}

    public int getDurata(){return durata;}
    public void setDurata(int durata){this.durata=durata;}

    public Integer getPret(){return pret;}
    public void setPret(Integer pret){this.pret=pret;}

    public Boolean getStare(){return stare;}
    public void setStare(Boolean stare){this.stare=stare;}

}
