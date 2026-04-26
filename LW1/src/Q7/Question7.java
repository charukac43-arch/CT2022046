package Q7;

import javax.swing.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Question7 {

    public static void main(String[] args) {

        Date now = new Date();

        SimpleDateFormat sdf =
                new SimpleDateFormat(
                        "hh:mm:ss a"
                );

         JFrame frame = new JFrame();

        frame.setSize(500,300);

        frame.setTitle(
                sdf.format(now)
        );

        frame.setVisible(true);

    }

}