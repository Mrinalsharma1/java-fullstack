package adv_java;

import java.awt.*;

public class TryCatchEx {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int res = a/b;
            System.out.println(res);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught : cannot divide by zero");
        }
//        System.exit(0);
        finally {
            System.out.println("program continue...");
        }

    }
}
