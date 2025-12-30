

import java.util.Scanner;

public class strong_number {
    public static void main() {
    Scanner sc = new Scanner(System.in);
    int n= sc.nextInt();
    int copy = n;
    int sum =0;
    while(n>0){
        int dig = n%10;
        int fact= 1;
        for (int i = 1; i<=dig; i++){
            fact = fact *i;
        }
        sum=sum+fact;
        n= n/10;

    }
        System.out.println(copy==sum?"strong number":"not strong number");


    }
}
