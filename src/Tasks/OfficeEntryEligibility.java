package Tasks;

import java.util.Scanner;
public class OfficeEntryEligibility {
    public static void main(String[] args) {
        
    	Scanner sc = new Scanner(System.in);

        int time = sc.nextInt();

        if (time <= 9) {
            System.out.println("ALLOWED");
        } else {
            System.out.println("LATE ENTRY");
        }

        sc.close();
    }
}
