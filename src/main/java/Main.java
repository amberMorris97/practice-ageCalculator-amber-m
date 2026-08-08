import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        int yearsUntilOneHundred = 100 - age;

        System.out.println("You will be 100 in " + yearsUntilOneHundred + " years!");
  }
}
