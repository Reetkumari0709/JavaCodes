

import java.util.Scanner;

public class basic_loop {
    public static  void main (String[]args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int arr[] = new int [size];
        for(int i =0;i<arr.length; i++){
            System.out.println("enter"+(i+1)+"element");
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
    }
}
