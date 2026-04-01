package jour01.job06;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
 public static void main(String[] args) {
    List<Integer> list = new ArrayList<>();
    int somme = 0;
    Scanner input = new Scanner(System.in);
        for (int i = 0; i < 5 ; i++) {
            System.out.println("Veuillez entrer un nombre entier : ");
            list.add(input.nextInt());
            somme += list.get(list.size() - 1);
        }
        input.close();
        System.out.println(list);
        System.out.println(somme / list.size());
 }
}