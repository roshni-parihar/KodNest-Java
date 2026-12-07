package UserInput;

import java.util.Scanner;

public class StringInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your age");
        int age = sc.nextInt();
        System.out.println("Age is:" + age);

        sc.nextLine(); // this will consume the next linne character left by sc.nextInt();

        System.out.println("Enter your full name");
        String fullName = sc.nextLine();
        System.out.println("Name is:" + fullName);

        System.out.println("Enter your height");
        float height = sc.nextFloat();
        System.out.println("Your height is:" + height);

        sc.close();
    }
}
