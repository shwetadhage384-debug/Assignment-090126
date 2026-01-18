package Tasks;

import java.util.Scanner;

public class EvenNumber {
    public static void main(String[] args) {
        
    	Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        
        int N = sc.nextInt();
        System.out.println("Even numbers between 1 and " + N + " are:");
        for (int i = 2; i <= N; i += 2) {  // Start from 2 and increment by 2
            System.out.print(i + " ");
        }
        sc.close();
    }
}
