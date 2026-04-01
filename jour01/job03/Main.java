package jour01.job03;

public class Main {
    public static void main(String[] args) {
        int[] T = new int[10];
        
        for (int i =0; i < T.length; i++){
        T[i] = i;
        }
        System.out.println("ITERATION");
        for (int i = 0; i < T.length; i++){
            System.out.println("T[" + i + "] = " + T[i]);
            
        }
        System.out.println("FIXE");
        System.out.println("T[0] = " + T[0]);
        System.out.println("T[1] = " + T[1]);
        System.out.println("T[5] = " + T[5]);
        System.out.println("T[9] = " + T[9]);
        // System.out.println("T[10] = " + T[10]); hors tableau 
    }
}



