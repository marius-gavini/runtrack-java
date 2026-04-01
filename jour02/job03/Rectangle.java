package jour02.job03;

public class Rectangle extends Figure {
    protected double largeur;
    protected double longueur;

    public Rectangle(double x, double y, double largeur, double longueur) {
        super(x, y);
        this.largeur = largeur;
        this.longueur = longueur;
    }

    // MODIFIE PAR LA NOUVELLE STRUCTURE
    //// Getter
    //public double getLargeur() {
    //    return largeur;
    //}
    //public double getLongueur() {
    //    return longueur;
    //}

    //// Setter
    //public void setLargeur(double largeur) {
    //    this.largeur = largeur;
    //}
    //public void setLongueur(double longueur) {
    //    this.longueur = longueur;
    //}

    // Surface
    public double surface() {
        return largeur * longueur;
    }
}

