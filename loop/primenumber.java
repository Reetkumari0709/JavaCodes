

import java.util.Scanner;

public class primenumber {
    public static void main(String[]agrgs){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int count=0;
        for (int i=1;i<=n;i++){
            if(n%1==0);
            count++;
        }
        if (count==2) {
            System.out.println("the number" + n + "is prime number ");
        }else{
            System.out.println("the number"+ n + "is not prime number");
        }
    }

}
