package jour01.job01;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Veuillez saisir un mot :");
        String str = input.nextLine();
        System.out.println("Vous avez saisi : " + str);
        input.close();

        Scanner intInput = new Scanner(System.in);
        System.out.println("Veuillez saisir un nombre entier :");
        int num = intInput.nextInt();
        System.out.println("Vous avez saisi le nombre : " + num);
        intInput.close();
    }
}
