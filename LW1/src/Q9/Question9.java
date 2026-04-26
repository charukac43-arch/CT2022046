package Q9;

import java.util.Scanner;

public class Question9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

         System.out.print("Enter text: ");

         String text = sc.nextLine();

        System.out.println(
                text.length()
        );

        System.out.println(
                text.charAt(0)
        );

        System.out.println(
                text.charAt(
                        text.length()-1
                )
        );

    }

}