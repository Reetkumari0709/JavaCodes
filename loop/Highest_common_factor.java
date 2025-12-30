

public class Highest_common_factor {
    public static void main (String[]args){
        int a = 14;
        int b = 8;
        int min = Math.min(a,b);
        int gcd =0;
        for(int i=min; i>=1; i--){
            if (a%i==0&& b%i==0){
                gcd =i;
                break;

            }
        }
        System.out.println(gcd);
    }
}
