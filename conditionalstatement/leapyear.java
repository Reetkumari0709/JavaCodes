

import java.util.Scanner;

public class leapyear {
    public static void main(String[]arg){
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        System.out.println("Enter the year");
        if (( year % 4 == 0 && year% 100!=0)|| (year %400==0)) {

            System.out.println("Leap year");
        } else{
            System.out.println("not leap year");


        }


    }

}
