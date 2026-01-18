package Tasks;

import java.util.Scanner;
public class DayTypeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int day = sc.nextInt();

        if (day >= 1 && day <= 5) {
            System.out.println("WORKING DAY");
        } 
        else if (day == 6 || day == 7) {
            System.out.println("WEEKEND");
        }

        sc.close();
    }
}
