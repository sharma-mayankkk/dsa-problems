package STRIVERaTOz.StackAndQueue.PreInPostFixConversion;

import java.util.Stack;

public class PrefixToInfixConversion {
    public static String convert(String s) {
        int i = s.length() - 1;
        Stack<String> st = new Stack<>();
        while (i >= 0) {
            char ch = s.charAt(i);
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9')) {
                st.push(String.valueOf(ch));
            } else {
                String t1 = st.pop();
                String t2 = st.pop();

                String temp = '(' + t1 + ch + t2 + ')';
                st.push(temp);
            }
            i--;
        }
        return st.peek();
    }

    public static void main(String[] args) {
        System.out.println(convert("*+ab-cd"));
    }
}
