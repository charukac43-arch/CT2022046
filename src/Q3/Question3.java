package Q3;

import java.util.Scanner;

public class Question3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("First name: ");
        String first = sc.next();

        System.out.print("Middle name: ");
        String middle = sc.next();

        System.out.print("Last name: ");
        String last = sc.next();

        System.out.println(
                first + " " +
                        middle.charAt(0) +
                        ". " +
                        last
        );

    }

}