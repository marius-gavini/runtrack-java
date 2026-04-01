package jour02.job03;

public class Cercle extends Figure {
    //protected double x; modifié par le super
    //protected double y; modifié par le super
    protected double rayon;
    
    /*public Cercle(double x, double y, double rayon) {
        this.x = x;
        this.y = y; modifié par le super */ 
    public Cercle  (double x, double y, double rayon) {
        super(x,y);
        this.rayon = rayon;
    }
    // Getter
    //public double getX() {
    //    return x;
    //}
    //public double getY() {
    //    return y;
    //}
    //public double getRayon() {
    //    return rayon;
    //}
    
    // Setter
    //public void setRayon(double rayon) {
    //    this.rayon = rayon;
    //}

    //public void setCentre(double x, double y) {
    //    this.x = x;
    //    this.y = y;
    //}

    // Surface
    public double surface(double rayon) {
        return (3.14 * (rayon * rayon));
    }
    
    public boolean estInterieur(double px, double py) {
        double distance = (px - x) * (px - x) + (py - y) * (py - y);
        return distance <= rayon *rayon;
    }

    public void affiche() {
        System.out.printf("Coordonnées du centre (%s ; %s)", x, y);
    }
}
