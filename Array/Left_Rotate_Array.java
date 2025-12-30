

import java.lang.reflect.Array;
import java.util.Arrays;

public class Left_Rotate_Array {
    public static void main (String[]args){
        int arr[]={10,20,30,40,50};
        int temp = arr[0];
        int n = arr.length;
        for(int i =0; i<n-1; i++){
            arr[i]= arr[i+1];
        }
        arr[n-1] = temp;
        System.out.println(Arrays.toString(arr));
    }
}
