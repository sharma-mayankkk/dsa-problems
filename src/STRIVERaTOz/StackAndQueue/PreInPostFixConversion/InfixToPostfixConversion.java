package STRIVERaTOz.StackAndQueue.PreInPostFixConversion;

import java.util.Stack;

public class InfixToPostfixConversion {
    public static int priority(char ch) {
        if (ch == '^') {
            return 3;
        } else if (ch == '/' || ch == '*') {
            return 2;
        } else if (ch == '+' || ch == '-') {
            return 1;
        }
        return -1;
    }

    public static String convert(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder ans = new StringBuilder();
        int i = 0;

        while (i < s.length()) {
            char ch = s.charAt(i);
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9')) {
                ans.append(ch);
            } else if (ch == '(') {
                st.push(ch);
            } else if (ch == ')') {
                while (!st.isEmpty() && st.peek() != '(') {
                    ans.append(st.peek());
                    st.pop();
                }
                st.pop();
            } else {
                while (!st.isEmpty() && priority(ch) <= priority(st.peek())) {
                    ans.append(st.peek());
                    st.pop();
                }
                st.push(ch);
            }
            i++;
        }
        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        return ans.toString();
    }

    public static void main(String[] args) {
        System.out.println(convert( "a+b*c^d-e^f*g+h"));
    }
}
