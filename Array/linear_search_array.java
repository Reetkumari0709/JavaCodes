

import java.util.Scanner;

public class linear_search_array {
    public static void main (String[]args){
        Scanner sc= new Scanner(System.in);
        int arr[]={2,7,10,3,5,19,78,65,34,98};
        System.out.println("enter search element");
        int se=sc.nextInt();
        int index =-1;

        for(int i=0; i<arr.length; i++){
            if(arr[i]==se){
                index=-1;
                break;
            }
        }
        if(index==1) System.out.println("not found");
        else System.out.println("found at"+index+"index");

    }
}
