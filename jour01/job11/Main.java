package jour01.job11;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    int somme = 1;
    Scanner input = new Scanner(System.in);
    System.out.println("Veuillez entrer un nombre entier : ");
    
    int n = input.nextInt();
    for (int i = 1; i <= n ; i++) {
        somme = somme * i;
    }
    input.close();
    System.out.println(somme);
    }
}