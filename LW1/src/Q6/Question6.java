package Q6;

import javax.swing.*;
import java.util.Scanner;

public class Question6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter width: ");
        int width = sc.nextInt();

        System.out.print("Enter height: ");
        int height = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter title: ");
        String title = sc.nextLine();

        JFrame frame = new JFrame();

        frame.setSize(width,height);

        frame.setTitle(title);

        frame.setVisible(true);

    }

}