import java.util.Scanner;
import java.util.Stack;

public class BalanceSymbolChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine().trim();

        if (!input.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        Stack<Character> stack = new Stack<>();
        boolean balanced = true;

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch == ';') {
                break;
            }
            if (ch == '(' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']') {
                if (stack.empty()) {
                    balanced = false;
                    break;
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(') || (ch == ']' && top != '[')) {
                    balanced = false;
                    break;
                }
            }
        }

        if (balanced && stack.empty()) {
            System.out.println("Balance");
        } else {
            System.out.println("Unbalance");
        }
    }
}
