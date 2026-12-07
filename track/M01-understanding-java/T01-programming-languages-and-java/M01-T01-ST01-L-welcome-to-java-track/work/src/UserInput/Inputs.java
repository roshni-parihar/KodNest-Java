package UserInput;

import java.util.Scanner;

public class Inputs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter byte value");
        byte a = sc.nextByte();
        System.out.println("Byte: " + a);

        System.out.println("Enter short value");
        short b = sc.nextShort();
        System.out.println("Short:" + b);

        System.out.print("Enterint value:");
        int f = sc.nextInt();
        System.out.println("Integer:" + f);

        System.out.println("Enter Long value");
        long c = sc.nextLong();
        System.out.println("Long:" + c);

        System.out.println("Enter float");
        float d = sc.nextFloat();
        System.out.println("float: " + d);

        System.out.println("enter boolean");
        boolean e = sc.nextBoolean();
        System.out.println("Boolean:" + e);

        sc.close();
    }
}
