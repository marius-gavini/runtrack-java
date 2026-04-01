package jour01.job09;
import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Veuillez entrer votre âge : ");
        int age = input.nextInt();
        if (age < 18) {
            System.out.println("Vous êtes mineur");
        } else if (age >= 18) {
            System.out.println("Vous êtes majeur");
        }
        input.close();
    }
}
