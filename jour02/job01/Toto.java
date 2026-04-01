package jour02.job01;

class Toto{
    int toto = 0;
    Toto(){
        toto = toto + 1;
    }
    /*public static void main(String[] tutu){
        Toto t1 = new Toto();
        Toto t2 = new Toto();
        System.out.println( "Toto:" + toto);
    }*/
}

/* Ce code n'est pas totalement complet pour marcher 
Toto qui est une méthode incrémente la valeur de toto de + 1 
mais dans la méthode main la valeur toto qui doit être static n'arrive 
pas à faire référence à cette valeur
 */