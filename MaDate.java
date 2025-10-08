import java.util.scanner;
public class MaDate {
    private int jour;
    private int mois;
    private int annee;

    public MaDate(int jour, int mois, int annee) {
        this.jour = jour;
        this.mois = mois;
        this.annee = annee;
    }

    public MaDate(int annee) {
        this.jour = 1;     
        this.mois = 1;     
        this.annee = annee;
    }

    public int getJour() { return jour; }
    public int getMois() { return mois; }
    public int getAnnee() { return annee; }

    
    public void setJour(int jour) { this.jour = jour; }
    public void setMois(int mois) { this.mois = mois; }
    public void setAnnee(int annee) { this.annee = annee; }

    @Override
    public String toString() {
        return jour + "/" + mois + "/" + annee;
    }

  public void ajouterUnJour() {
    jour++;


    if (mois == 1 || mois == 3 || mois == 5 || mois == 7 || mois == 8 || mois == 10 || mois == 12) {
        
        if (jour > 31) {
            jour = 1;
            mois++;
        }
    } else if (mois == 4 || mois == 6 || mois == 9 || mois == 11) {
       
        if (jour > 30) {
            jour = 1;
            mois++;
        }
    } else if (mois == 2) {
    
        if (estBissextile(annee)) {
            if (jour > 29) {
                jour = 1;
                mois++;
            }
        } else {
            if (jour > 28) {
                jour = 1;
                mois++;
            }
        }
    }

    if (mois > 12) {
        mois = 1;
        annee++;
    }
}

private boolean estBissextile(int annee) {
    return (annee % 400 == 0) || (annee % 4 == 0 && annee % 100 != 0);
}




    public void ajouterPlusieursJours(int n) {
        for (int i = 0; i < n; i++) {
            ajouterUnJour();
        }
    }

    public void ajouterUnMois() {
        mois++;
        if (mois > 12) {
            mois = 1;
            annee++;
        }
    }

    public void ajouterUnAn() {
        annee++;
    }
    

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Donner jour d1: ");
        int j1 = s.nextInt();
        System.out.print("Donner mois d1: ");
        int m1 = s.nextInt();
        System.out.print("Donner année d1: ");
        int a1 = s.nextInt();
        MaDate d1 = new MaDate(j1, m1, a1);

        
        System.out.print("Donner jour d2: ");
        int j2 = s.nextInt();
        System.out.print("Donner mois d2: ");
        int m2 = s.nextInt();
        System.out.print("Donner année d2: ");
        int a2 = s.nextInt();
        MaDate d2 = new MaDate(j2, m2, a2);

        
        System.out.print("Donner année d3: ");
        int a3 = s.nextInt();
        MaDate d3 = new MaDate(a3);

    
        d2.setJour(10);
        d2.setMois(5);

        System.out.println("Date 1: " + d1);
        System.out.println("Date 2: " + d2);
        System.out.println("Date 3: " + d3);

    
        d1.ajouterUnJour();
        System.out.println("Date 1 après +1 jour: " + d1);

        d1.ajouterPlusieursJours(20);
        System.out.println("Date 1 après +20 jours: " + d1);

        d2.ajouterUnMois();
        System.out.println("Date 2 après +1 mois: " + d2);

        d3.ajouterUnAn();
        System.out.println("Date 3 après +1 an: " + d3);

        s.close();
    }
}

