package jour01.job13;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 
            System.out.println("Veuillez entrer un chiffre entier n inférieur à 9");
            int x = input.nextInt();
        if (x > 9 ) {
            System.out.println("Veuillez entrer un chiffre entier n inférieur à 9");
            x = input.nextInt();
        } else {
            for ( int i= 1 ; i <=10; i++) {
                int str = (i * x); 
                System.out.println(i + " * " + x + " = " + str);
            }
         }     
        input.close();
    }
}
