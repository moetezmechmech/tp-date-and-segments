public class Segment {
    private Point extr1;
    private Point extr2;

    public Segment() {
        this.extr1 = new Point("A", 0, 0);
        this.extr2 = new Point("B", 1, 0);
    }

    public Segment(Point extr1, Point extr2) {
        this.extr1 = extr1;
        this.extr2 = extr2;
    }

    public String toString() {
        return "[" + extr1.getNom() + " " + extr2.getNom() + "]";
    }

    public double longueur() {
        return extr1.distance(extr2);
    }

    public boolean appartient(Point p) {
        double d1 = extr1.distance(p);
        double d2 = p.distance(extr2);
        double d = extr1.distance(extr2);
        return Math.abs((d1 + d2) - d) < 0.0001;
    }

    public void translaterSeg(int a, int b) {
        extr1.setAbs(extr1.getAbs() + a);
        extr1.setOrd(extr1.getOrd() + b);
        extr2.setAbs(extr2.getAbs() + a);
        extr2.setOrd(extr2.getOrd() + b);
    }
}
