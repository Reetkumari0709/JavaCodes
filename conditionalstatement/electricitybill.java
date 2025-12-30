

import java.util.Scanner;

public class electricitybill {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the unit");
        int unit = sc.nextInt();
        double amount = 0;
        if (unit>0 && unit<=100) {
            amount = unit * 4.2;
        }else if (unit >100 && unit <=200) {
            amount = (100 * 4.2) + (unit - 100) * 6;
        }else if (unit>200 && unit<=400) {
            amount=(100*4.2)+(100*6)+(100*8)+(unit-400)*13;
            System.out.println(amount);
    }

    }
}
