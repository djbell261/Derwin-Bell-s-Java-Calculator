import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
       // Scanner class activate
        Scanner scanner = new Scanner(System.in);

        // Make variables to take inputs, numbers and operators
        double num1, num2, total;
        char operator;

        /* Introduce what the program is and then ask for #s
        and operators for the problem to be solved */

        System.out.println("HELLO THIS IS DERWIN BELL'S FANTASTIC CALCULATOR!");

        System.out.println("WHAT IS THE FIRST NUMBER TO YOUR PROBLEM?");
        num1 = scanner.nextDouble();

        System.out.println("WHAT IS YOUR SECOND NUMBER?");
        num2 = scanner.nextDouble();

        System.out.println("WHAT DO YOU WISH TO DO WITH THESE NUMBERS?");
        System.out.println("TYPE IN OPERATOR");
        System.out.println("+ , - , * , / , % " );
        operator = scanner.next().charAt(0);

        System.out.println("GOOD JOB");


        // Now Develop Your switch cases to solve the problem

        switch (operator) {
            case '+':
                total = num1 + num2;
                System.out.println("YOUR ANSWER IS " +total);
            case '-':
                total = num1 - num2;
                System.out.println("YOUR ANSWER IS " +total);
                break;
            case '*':
                total = num1 * num2;
                System.out.println("YOUR ANSWER IS " +total);
                break;
            case '/':
                total = num1 / num2;
                System.out.println("YOUR ANSWER IS " +total);
                break;
            case '%':
                total = num1 % num2;
                System.out.println("YOUR ANSWER IS " +total);
                break;
            default:
                System.out.println("NOT AN OPTION (PLEASE PICK ON OF THE GIVEN OPERATORS)");
                System.exit(0);
                break;
        }




    }
}