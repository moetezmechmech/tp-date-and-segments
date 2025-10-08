public class Point {
    private int abs;
    private int ord;
    private String nom;

    public Point() {
        this.nom = "A";
        this.abs = 0;
        this.ord = 0;
    }

    public Point(String nom, int abs, int ord) {
        this.nom = nom;
        this.abs = abs;
        this.ord = ord;
    }

    public void affiche() {
        System.out.println(nom + " (" + abs + ", " + ord + ")");
    }

    public double distance(Point p) {
        double dx = this.abs - p.abs;
        double dy = this.ord - p.ord;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public int getAbs() {
        return abs;
    }

    public void setAbs(int abs) {
        this.abs = abs;
    }

    public int getOrd() {
        return ord;
    }

    public void setOrd(int ord) {
        this.ord = ord;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}
