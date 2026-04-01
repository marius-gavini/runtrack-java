package jour01.job05;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("Veuillez entrer un premier nombre entier : ");
        int i1 = input.nextInt();
        list.add(i1);
        
        System.out.println("Veuillez entrer un second nombre entier : ");
        int i2 = input.nextInt();
        list.add(i2);

        System.out.println("Veuillez entrer un troisième nombre entier : ");
        int i3 = input.nextInt();
        list.add(i3);
    
        // input.close();
        System.out.println(list);
        Collections.sort(list);
        System.out.println(list);
        System.out.println(list.get(list.size() - 1));
        // Deuxieme methode avec boucle
        List<Integer> list2 = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            System.out.println("Veuillez entrer un nombre entier : ");
            list2.add(input.nextInt());
        }
        input.close();
        System.out.println(list2);
        Collections.sort(list2);
        System.out.println(list2.get(list2.size() - 1));
    }
}
