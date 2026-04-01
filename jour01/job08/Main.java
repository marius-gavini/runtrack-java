package jour01.job08;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    int somme = 0;
    
    Scanner input = new Scanner(System.in);
    System.out.println("Veuillez entrer un nombre entier : ");
    
    int n = input.nextInt();
    for (int i = 0; i < n ; i++) {
        somme += Math.pow(i, 3);
    }
    input.close();
    System.out.println(somme);
    }
}
