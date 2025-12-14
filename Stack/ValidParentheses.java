import java.util.Stack;

public class ValidParentheses {
    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {
            // If it's an opening bracket, push it to the stack
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            // If it's a closing bracket, check for matching opening bracket
            else if (ch == ')' || ch == '}' || ch == ']') {
                // If stack is empty or top doesn't match, return false
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }
        // If stack is empty, all brackets are matched
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("()"));        // Output: true
        System.out.println(isValid("()[]{}"));    // Output: true
        System.out.println(isValid("(]"));        // Output: false
        System.out.println(isValid("([)]"));      // Output: false
        System.out.println(isValid("{[]}"));      // Output: true
    }
}
