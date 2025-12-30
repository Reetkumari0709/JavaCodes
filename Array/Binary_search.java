

import java.util.Scanner;

public class Binary_search {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int arr[]={2,7,10,13,15,19,78,85,94,98};
        System.out.println("Enter search element");
        int se = sc.nextInt();
        int index = -1, first =0, last = arr.length -1;
        while (first<=last){
            int mid = (first+last) / 2;
            if (arr[mid]== se){
                index = mid;
                break;
            } else if (arr[mid]<se) first = mid + 1;
            else last = mid -1;


            }
        if (index == -1) System.out.println("not found");
        System.out.println("found at"+ index + "index");

        }

    }

