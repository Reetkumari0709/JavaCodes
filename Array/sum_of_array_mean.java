

import java.util.Scanner;

public class sum_of_array_mean {
    public static void main() {
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] =new int[n];
        int sum =0;
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            sum=sum + arr[i];
        }
        System.out.println("sum="+sum);
        System.out.println("mean="+(sum/arr.length));


    }

}
