

import java.util.Arrays;

public class bubble_short {
    public static void main(String[]args){
        int arr[] = {8,1,18,3,20,24,21};  
        int n = arr.length;
        for (int i = 0; i < n-1; i++) {
            for(int j=0;j<n-1-j;j++){
                if(arr[i]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1]= temp;
                }
            }

        }
        System.out.println(Arrays.toString(arr));
    }
}
