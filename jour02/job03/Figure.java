package jour02.job03;

public class Figure {
    protected double x;
    protected double y;

    public Figure( double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void affiche() {
        System.out.printf("Coordonnées du centre sont ( %s ; %s )", x, y);
    }

    public void setCentre(double x, double y) {
        this.x = x;
        this.y = y;
    }
}
