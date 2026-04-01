package jour01.job04;
import java.util.Scanner;
public class Main {
   public static void main(String[] args){ 
    Scanner input = new Scanner(System.in);
    System.out.println("Veuillez entrer un nombre entier : ");
    int i = input.nextInt();
    System.out.println(i * i); 
    input.close();
    }
}
