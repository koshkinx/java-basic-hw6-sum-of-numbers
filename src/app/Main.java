package app;

public class Main {
    public static void main(String[] args) {
        int sum = 0;
        int counter = 1;

        for (int i = 1; i <= 6; i++) {
            sum += i;
            System.out.println(counter + ") Num is " + i + ", sum is " + sum);
            counter++;
        }

        System.out.println("----------------------");
        System.out.println("Sum of numbers is " + sum);
    }
}
