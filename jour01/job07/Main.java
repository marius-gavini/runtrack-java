package jour01.job07;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Veuillez entrer un nombre pour faire la somme des entiers de 0 à lui même");
        int i = input.nextInt();
        input.close();
        System.out.println((i*(i+1))/2); // somme des entiers n(n+1)/2
    }
}