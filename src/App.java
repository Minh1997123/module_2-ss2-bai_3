import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scnaner = new Scanner(System.in);

        System.out.print("moi nhap so can tinh tong : ");
        int number = Integer.parseInt(scnaner.nextLine());
        int newNumber = number;
        int sum = 0;

        if (newNumber < 0) {
            newNumber = Math.abs(newNumber);
        }
        ;
        while (newNumber != 0) {
            sum = sum + newNumber % 10;
            newNumber = newNumber / 10;
        }
        ;
        System.out.printf("tong cua cac so la : %d", sum);

    }
}
