import java.util.regex.Pattern;

public class Uzivatel {
    private String jmeno;
    private String prijmeni;
    private String uzivatelJmeno;
    private String heslo;


    public Uzivatel(String jmeno, String prijmeni, String uzivatelJmeno, String heslo) {
        this.setJmeno(jmeno);
        this.setPrijmeni(prijmeni);
        this.setUzivatelJmeno(uzivatelJmeno);
        this.setHeslo(heslo);
    }

    public String getJmeno() {
        return jmeno;
    }

    public String getPrijmeni() {
        return prijmeni;
    }

    public String getUzivatelJmeno() {
        return uzivatelJmeno;
    }

    public String getHeslo() {
        return heslo;
    }

    public void setJmeno(String jmeno) {
        if (jmeno.matches("^[A-Z]{1}[a-z]+$")){
            this.jmeno = jmeno;
        }
        else {throw new IllegalArgumentException("Spatnej format jmena");}

    }

    public void setPrijmeni(String prijmeni) {
        if (prijmeni.matches("^[A-Z]{1}[a-z]+$")){
            this.prijmeni = prijmeni;
        }
        else {throw new IllegalArgumentException("Spatnej format prijmeni");}

    }

    public void setUzivatelJmeno(String uzivatelJmeno) {
        if (uzivatelJmeno.matches("^[A-Za-z]+\\w+$")){
            this.uzivatelJmeno = uzivatelJmeno;
        }
        else {throw new IllegalArgumentException("Spatnej format prezdivky");}
    }

    public void setHeslo(String heslo) {
        if (heslo.matches("^[A-Za-z0-9]{10,}$")){
            this.heslo = heslo;
        }
        else {throw new IllegalArgumentException("Spatnej format heslo");}
    }

    @Override
    public String toString() {
        return "Jmeno: "+jmeno+", Prijmeni: "+prijmeni+", Prezdivka: "+uzivatelJmeno+", Heslo: "+heslo;
    }
}
