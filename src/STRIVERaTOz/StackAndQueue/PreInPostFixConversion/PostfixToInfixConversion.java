package STRIVERaTOz.StackAndQueue.PreInPostFixConversion;

import java.util.Stack;

public class PostfixToInfixConversion {
    public static String convert(String s) {
        int i = 0;
        Stack<String> st = new Stack<>();

        while (i < s.length()) {
            char ch = s.charAt(i);
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9')) {
                st.push(String.valueOf(ch));
            } else {
                String t1 = st.pop();
                String t2 = st.pop();
                String combine = "(" + t2 + ch + t1 + ")";
                st.push(combine);
            }
            i++;
        }
        return st.pop();
    }

    public static void main(String[] args) {
        System.out.println(convert("abc*+"));
    }
}
