

public class second_greatest_element {
    public static void main (String[]args){
        int [] arr = {10,15,20,30,80};
        int first = Math.max(arr[0],arr[1]);
        int second = Math.min(arr[0],arr[1]);
        for(int i=2;i< arr.length; i++){
            if(arr[i]> first){
                second = first;
                first = arr[i];
            } else if (arr[i]>second) {
                second = arr[i];

            }
        }
        System.out.println("second largest=+"+ second);
    }
}
