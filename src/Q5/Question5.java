package Q5;

import java.util.Date;
import java.text.SimpleDateFormat;

public class Question5 {

    public static void main(String[] args) {

         Date today = new Date();

        SimpleDateFormat sdf =
                new SimpleDateFormat(
                        "EEEE, MMMM dd, yyyy"
                );

        System.out.println(
                sdf.format(today)
        );

    }

}