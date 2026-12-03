import java.util.Scanner;
import java.util.Stack;

public class InfixPostfixConverter {
    static int precedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
        }
        return -1;
    }

    public static String convertToPostfix(String infix) {
        Stack<Character> stack = new Stack<>();
        StringBuilder postfix = new StringBuilder();
        int i = 0;

        while (i < infix.length()) {
            char ch = infix.charAt(i);

            if (Character.isWhitespace(ch)) {
                i++;
                continue;
            }

            // Handle multi-digit numbers or letters
            if (Character.isLetterOrDigit(ch)) {
                while (i < infix.length() && Character.isLetterOrDigit(infix.charAt(i))) {
                    postfix.append(infix.charAt(i));
                    i++;
                }
                postfix.append(' ');
                continue;
            } else if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                while (!stack.empty() && stack.peek() != '(') {
                    postfix.append(stack.pop()).append(' ');
                }
                if (!stack.empty()) {
                    stack.pop(); // Discard '('
                }
            } else {
                while (!stack.empty() && precedence(stack.peek()) >= precedence(ch)) {
                    postfix.append(stack.pop()).append(' ');
                }
                stack.push(ch);
            }
            i++;
        }

        while (!stack.empty()) {
            postfix.append(stack.pop()).append(' ');
        }

        return postfix.toString().trim();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String infix = scanner.nextLine();
        System.out.println(convertToPostfix(infix));
    }
}
