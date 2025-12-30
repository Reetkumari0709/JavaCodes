

public class  harshadnumber {
    public static void main (String[]args) {
        int n=18;
        int copy = n;
        int sum =0;

        while (n>0) {
            int lastdigit = n % 10;
            sum += lastdigit;
            n /= 10;
        }
        System.out.println(copy%sum==0?"harshad number":"Not a harshad number");
    }
}
