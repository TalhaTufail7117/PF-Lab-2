import java.util.Scanner;
public class GradeTask3 {
    public static void main(String[] args) {
    Scanner console = new Scanner(System.in);

        final int SECRET = 11;
        final double RATE = 12.50;
        int num1, num2, newNum;
        String name;
        double hoursWorked, wages;

        System.out.print("Enter first integer (num1): ");
        num1 = console.nextInt();
        System.out.print("Enter second integer (num2): ");
        num2 = console.nextInt();

        System.out.println("\nThe value of num1 = " + num1 + " and the value of num2 = " + num2);
        newNum = (num1 * 2) + num2;
        System.out.println("The new value of newNum = " + newNum);

        newNum = newNum + SECRET;
        System.out.println("After adding SECRET, newNum = " + newNum + " (Updated value)");

        System.out.print("\nEnter your last name: ");
        name = console.next();

        System.out.print("Enter hours worked (0 - 70): ");
        hoursWorked = console.nextDouble();

        wages = hoursWorked * RATE;

        System.out.println("\nName: " + name);
        System.out.println("Pay Rate: $" + RATE);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Salary: $" + wages);
    }
}
