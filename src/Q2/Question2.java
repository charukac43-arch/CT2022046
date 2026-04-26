package Q2;

import javax.swing.*;
import java.util.Scanner;

public class Question2 {

    public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String first = sc.next();

        System.out.print("Enter last name: ");
        String last = sc.next();

        JFrame frame = new JFrame();

         frame.setSize(500,300);

         frame.setTitle(first + " " + last);

         frame.setVisible(true);
    }

}