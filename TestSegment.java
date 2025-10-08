public class TestSegment {
    public static void main(String[] args) {
        Point p1 = new Point("A", 0, 0);
        Point p2 = new Point("B", 3, 4);
        Point p3 = new Point("C", 1, 1);

        System.out.println("Les points :");
        p1.affiche();
        p2.affiche();
        p3.affiche();

        Segment s1 = new Segment(p1, p2);

        System.out.println("\nLe segment est : " + s1);
        System.out.println("Longueur du segment : " + s1.longueur());

        if (s1.appartient(p3))
            System.out.println("Le point " + p3.getNom() + " appartient au segment.");
        else
            System.out.println("Le point " + p3.getNom() + " n'appartient pas au segment.");

        s1.translaterSeg(2, 1);
        System.out.println("\nAprès translation : " + s1);
        System.out.println("Nouvelle longueur : " + s1.longueur());
    }
}
