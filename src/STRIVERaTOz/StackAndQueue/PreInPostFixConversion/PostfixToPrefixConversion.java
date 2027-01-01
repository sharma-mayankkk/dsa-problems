package STRIVERaTOz.StackAndQueue.PreInPostFixConversion;

import java.util.Stack;

public class PostfixToPrefixConversion {
    public static String convert(String s) {
        int i = 0;
        Stack<String> st = new Stack<>();
        while (i<s.length()) {
            char ch = s.charAt(i);
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9')) {
                st.push(String.valueOf(ch));
            } else {
                String t1 = st.pop();
                String t2 = st.pop();

                String temp = ch + t2 + t1;
                st.push(temp);
            }
            i++;
        }
        return st.peek();
    }

    public static void main(String[] args) {
        System.out.println(convert("abc*+d-"));
    }
}
