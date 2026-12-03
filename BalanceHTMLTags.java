import java.util.Scanner;
import java.util.Stack;

public class BalanceHTMLTags {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String html = scanner.nextLine();
        Stack<String> stack = new Stack<>();
        boolean balanced = true;

        int i = 0;
        while (i < html.length()) {
            if (html.charAt(i) == '<') {
                int closeIdx = html.indexOf('>', i);
                if (closeIdx == -1) {
                    balanced = false;
                    break;
                }
                String tag = html.substring(i, closeIdx + 1);

                if (tag.equals("<p>") || tag.equals("<b>") || tag.equals("<i>") || tag.equals("<u>")) {
                    stack.push(tag);
                } else if (tag.equals("</p>") || tag.equals("</b>") || tag.equals("</i>") || tag.equals("</u>")) {
                    if (stack.empty()) {
                        balanced = false;
                        break;
                    }
                    String openTag = stack.pop();
                    String expectedClose = "</" + openTag.substring(1);
                    if (!tag.equals(expectedClose)) {
                        balanced = false;
                        break;
                    }
                }
                i = closeIdx + 1;
            } else {
                i++;
            }
        }

        if (balanced && stack.empty()) {
            System.out.println("Balance");
        } else {
            System.out.println("Not balance");
        }
    }
}
