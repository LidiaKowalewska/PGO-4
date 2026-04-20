import java.util.ArrayList;

public class BiuroUbezpieczen {

    private String nazwa;
    private ArrayList<Polisa> polisy;

    public BiuroUbezpieczen(String nazwa) {
        this.nazwa = nazwa;
        this.polisy = new ArrayList<>();
    }

    public String getNazwa() {
        return nazwa;
    }

    public void dodajPolise(Polisa polisa){
        this.polisy.add(polisa);
    }

    public void  wypiszRaport(){
        String s = "";
        for (Polisa polisa : polisy){
            s += polisa.toString() + "\n";
        }
        System.out.println(s);
    }

    public double policzLacznaSkladke(){
        double policz = 0;
        for (Polisa polisa : polisy){
            policz += polisa.obliczSkladkeKoncowa();
        }
        return policz;
    }

    public double policzLacznaPrognozeOdnowien(){
        double policz = 0;
        for (Polisa polisa : polisy){
            policz += polisa.obliczSkladkeOdnowieniowa();
        }
        return policz;
    }

    public int policzPolisyWysokiegoRyzyka(){
        int policz = 0;
        for (Polisa polisa : polisy){
            if (polisa.pobierzPodsumowanieRyzyka().equals("wysokie ryzyko")) {
                policz += 1;
            }
        }
        return policz;
    }

    public Polisa znajdzPoNumerze(String numerPolisy){
        Polisa p = null;
        for (Polisa polisa : polisy){
            if (polisa.getNumerPolisy().equals(numerPolisy)){
                p = polisa;
            }
        }
        return p;
    }

    public void wypiszTanszeNiz(double prog){
        for (Polisa polisa : polisy){
            if (polisa.getSkladkaBazowa() <= prog){
                System.out.println(polisa.toString());
            }
        }
    }

}
