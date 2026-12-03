import java.util.Scanner;
import java.util.Stack;

public class PostfixMachine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine().trim();

        if (!line.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        // Remove trailing ';' and split by spaces
        String expr = line.substring(0, line.length() - 1).trim();
        Scanner tokens = new Scanner(expr);
        Stack<Integer> stack = new Stack<>();

        while (tokens.hasNext()) {
            if (tokens.hasNextInt()) {
                stack.push(tokens.nextInt());
            } else {
                String op = tokens.next();
                int operand2 = stack.pop();
                int operand1 = stack.pop();

                switch (op) {
                    case "+":
                        stack.push(operand1 + operand2);
                        break;
                    case "-":
                        stack.push(operand1 - operand2);
                        break;
                    case "*":
                        stack.push(operand1 * operand2);
                        break;
                    case "/":
                        stack.push(operand1 / operand2);
                        break;
                }
            }
        }

        System.out.println(stack.pop());
    }
}
