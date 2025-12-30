

import javax.swing.*;
import java.util.Scanner;

public class validvoter {
    public static void main (String[]arg){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the name");
        String name= sc. nextLine();
        System.out.println("Enter the age");
        int age = sc.nextInt();
        if (age>=18) {
            System.out.println("hey" + name + "you are eligible");
        }else{
            System.out.println("hey"+name+"you are not eligible");
        }

    }

}
