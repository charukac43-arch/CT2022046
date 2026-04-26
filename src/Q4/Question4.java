package Q4;

import java.util.Date;
import java.text.SimpleDateFormat;

public class Question4 {

    public static void main(String[] args) {

        Date today = new Date();

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd MMM yyyy");

        System.out.println(
                sdf.format(today)
        );

    }

}