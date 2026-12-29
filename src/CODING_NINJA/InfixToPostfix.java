package CODING_NINJA;

import java.util.Stack;

//Problem statement
//You are given a string 'exp' which is a valid infix expression.
//
//
//
//Convert the given infix expression to postfix expression.
//
//
//
//Note:
//Infix notation is a method of writing mathematical expressions in which operators are placed between operands.
//
//For example, "3 + 4" represents the addition of 3 and 4.
//
//Postfix notation is a method of writing mathematical expressions in which operators are placed after the operands.
//
//For example, "3 4 +" represents the addition of 3 and 4.
//
//Expression contains digits, lower case English letters, ‘(’, ‘)’, ‘+’, ‘-’, ‘*’, ‘/’, ‘^’.
public class InfixToPostfix {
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

    public static String infixToPostfix(String exp) {
        // Write your code here
        StringBuilder ans = new StringBuilder();
        int i = 0;
        Stack<Character> st = new Stack<>();

        while (i < exp.length()) {
            char ch = exp.charAt(i);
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
}
