package STRIVERaTOz.StackAndQueue.MonotonicStack;

import java.util.*;

//An integer array arr is given. For every position, find the first later element with a value strictly greater than the value at the current position.
//
//Store -1 for every position without a greater value on the right. Return all answers in the original array order.
//
//Example 1
//Input: arr = [4, 5, 2, 10, 8]
//Output: [5, 10, 10, -1, -1]
//Explanation: Value 5 is the first greater value after 4. Value 10 is the first greater value after both 5 and 2. No greater value appears after 10 or 8.
//
//Example 2
//Input: arr = [3, 3, 2]
//Output: [-1, -1, -1]
//Explanation: Equal values are not strictly greater. No position has a strictly greater value on the right.
public class NextGreaterElement_I {
    public static ArrayList<Integer> nextGreaterElement(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int i = arr.length - 1;
        ArrayList<Integer> ans = new ArrayList<>(Collections.nCopies(arr.length, -1));


        while (i >= 0) {
            int ele = arr[i];
            while (!st.isEmpty() && st.peek() <= ele) {
                st.pop();
            }

            if (!st.isEmpty()) {
                ans.set(i, st.peek());
            }
            st.push(ele);
            i--;
        }
        return ans;
    }

    //LeetCode Variation of the Problem:
    public static int[] nextGreaterEle(int[] arr1, int[] arr2) {
        Map<Integer, Integer> map = new HashMap<>();
        Stack<Integer> st = new Stack<>();

        int i = arr2.length - 1;

        while (i >= 0) {
            while (!st.isEmpty() && arr2[i] >= st.peek()) {
                st.pop();
            }
            if (st.isEmpty()) {
                map.put(arr2[i], -1);
            } else map.put(arr2[i], st.peek());
            st.push(arr2[i]);
            i--;
        }
        int[] ans = new int[arr1.length];

        for (int j = 0; j < arr1.length; j++) {
            ans[j] = map.get(arr1[j]);
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] arr1 = {4, 1, 2}, arr2 = {1, 3, 4, 2};
        System.out.println(Arrays.toString(nextGreaterEle(arr1, arr2)));
    }
}
