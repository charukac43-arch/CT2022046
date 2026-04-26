package Q8;

import java.util.Scanner;

public class Question8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

         System.out.print("Enter sentence with one ! : ");

        String text = sc.nextLine();

        int pos = text.indexOf("!");

        String part1 =
                text.substring(0,pos);

        String part2 =
                text.substring(pos+1);

         System.out.println(part1);

        System.out.println(part2);

    }

}