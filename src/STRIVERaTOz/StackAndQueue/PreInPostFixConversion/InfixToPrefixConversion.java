package STRIVERaTOz.StackAndQueue.PreInPostFixConversion;

import java.util.Stack;

public class InfixToPrefixConversion {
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
        //reverse the infix expression
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();

        //interchange the opening parentheses with closing and vice-versa
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == ')') {
                sb.setCharAt(i, '(');
            } else if (sb.charAt(i) == '(') {
                sb.setCharAt(i, ')');
            }
        }

        int i = 0;
        StringBuilder ans = new StringBuilder();
        Stack<Character> st = new Stack<>();

        //do the postfix conversion
        while (i < sb.length()) {
            char ch = sb.charAt(i);
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9')) {
                ans.append(ch);
            } else if (ch == '(') {
                st.push(ch);
            } else if (ch == ')') {
                while (!st.isEmpty() && st.peek() != '(') {
                    ans.append(st.pop());
                }
                st.pop();
            } else {
                //special case handling for the exponent operator
                if (ch == '^') {
                    while (!st.isEmpty() && priority(ch) <= priority(st.peek())) {
                        ans.append(st.pop());
                    }
                } else {
                    while (!st.isEmpty() && priority(ch) < priority(st.peek())) {
                        ans.append(st.pop());
                    }
                }
                st.push(ch);
            }
            i++;
        }
        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(convert("(a+b)*c"));
    }
}
