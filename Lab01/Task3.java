import java.util.Scanner;

public class Task3 {

    final static int password = 1234;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int userPassword = scanner.nextInt();

        if (userPassword == password) {

            System.out.println("Hello, Agent");

        } else {

            System.out.println("Access denied");

        }

    }

}