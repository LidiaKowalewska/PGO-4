public class Polisa {

    private String numerPolisy;
    private String klient;
    private double skladkaBazowa;
    private int poziomRyzyka;
    private double wartoscPojazdu;
    private boolean czyMaAlarm;
    private boolean czyBezszkodowyKlient;

    private static int liczbaUtworzonychPolis = 0;

    private static final double OPLATA_ADMINISTRACYJNA = 50.0;

    public Polisa(String numerPolisy, String klient, double skladkaBazowa, int poziomRyzyka, double wartoscPojazdu, boolean czyMaAlarm, boolean czyBezszkodowyKlient) {
        this.numerPolisy = numerPolisy;
        this.klient = klient;
        this.skladkaBazowa = skladkaBazowa;
        this.poziomRyzyka = poziomRyzyka;
        this.wartoscPojazdu = wartoscPojazdu;
        this.czyMaAlarm = czyMaAlarm;
        this.czyBezszkodowyKlient = czyBezszkodowyKlient;
        liczbaUtworzonychPolis++;
    }

    public String getNumerPolisy() {
        return numerPolisy;
    }

    public String getKlient() {
        return klient;
    }

    public double getSkladkaBazowa() {
        return skladkaBazowa;
    }

    public int getPoziomRyzyka() {
        return poziomRyzyka;
    }

    public double getWartoscPojazdu() {
        return wartoscPojazdu;
    }

    public boolean getCzyMaAlarm() {
        return czyMaAlarm;
    }

    public boolean getCzyBezszkodowyKlient() {
        return czyBezszkodowyKlient;
    }

    public static int getLiczbaUtworzonychPolis() {
        return liczbaUtworzonychPolis;
    }


    public double obliczSkladkeKoncowa() {
        double skladka = skladkaBazowa;
        skladka += OPLATA_ADMINISTRACYJNA;
        skladka += poziomRyzyka * 120;
        if (wartoscPojazdu >= 70000) {
            skladka += 200;
        } else if (wartoscPojazdu >= 50000) {
            skladka += 100;
        } else
            skladka += 0;

        if (czyMaAlarm) {//jeśli jest alarm 5% znizki
            skladka += 0.95;
        }

        if (czyBezszkodowyKlient) {//20% za bezszkodowosc
            skladka += 0.80;
        }

        if (skladka <= 500) {//minimalna skladka
            skladka = 500;
        }

        return skladka;

}

    public double obliczSkladkeOdnowieniowa(){
        double skladka = obliczSkladkeKoncowa();
        if (czyBezszkodowyKlient) {
            skladka += 0.8;
        }else
            skladka += 1.4;

        return skladka;
    }

    public String pobierzPodsumowanieRyzyka(){
        int Ryzyko = poziomRyzyka;
       if (czyBezszkodowyKlient) {
           Ryzyko -= 2;
       }else Ryzyko += 2;

        if (czyMaAlarm) {
            Ryzyko -= 1;
        }else Ryzyko += 1;

        if (Ryzyko <= 0) {
            Ryzyko = 1;
        }
        String opis = "";
        if (Ryzyko <= 2) {
            opis = "niskie ryzyko";

        }else if (Ryzyko <= 4) {
            opis = "srednie ryzyko";

        }else opis = "wysokie ryzyko";
        return opis;
        }


        public static int pobierzLiczbeUtworzonychPolis(){
        return liczbaUtworzonychPolis;
        }

    @Override
    public String toString() {

        return String.format("numerPolisy: %s | klient: %s | skladkaBazowa %.2f zł | poziomRyzyka: %s | wartoscPojazdu %.2f zł | czyMaAlarm %s | czyBezszkodowyklient %s ", numerPolisy, klient, skladkaBazowa, poziomRyzyka, wartoscPojazdu, czyMaAlarm, czyBezszkodowyKlient);
    }

    @Override
    public boolean equals(Object o) {
        Polisa toCheck = (Polisa) o;
        if (this.numerPolisy.equals(toCheck.getNumerPolisy()))
            return true;
        else
            return false;
    }
}


