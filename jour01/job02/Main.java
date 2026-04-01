package jour01.job02;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Veuillez saisir un prénom :");
        String str = input.nextLine();
        System.out.println("Bonjour: " + str);
        input.close();
    }
}