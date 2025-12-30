

public class Sorted_element {
    public static void main() {
        int [] arr = {1,3,5,7,0};
        boolean issorted = true;
        for(int i =1; i< arr.length; i++){
            if(arr[i-1]<arr[i]){
                issorted = false;
                break;

            }
        }
        System.out.println(issorted);

    }
}
