package LEETCODE;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

//The next greater element of some element x in an array is the first greater element that is to the right of x in the same array.
//
//You are given two distinct 0-indexed integer arrays nums1 and nums2, where nums1 is a subset of nums2.
//
//For each 0 <= i < nums1.length, find the index j such that nums1[i] == nums2[j] and determine the next greater element of nums2[j] in nums2. If there is no next greater element, then the answer for this query is -1.
//
//Return an array ans of length nums1.length such that ans[i] is the next greater element as described above.
public class leetCode_496 {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();
        Stack<Integer> st = new Stack<>();
        int i = nums2.length - 1;

        while (i >= 0) {
            while (!st.isEmpty() && nums2[i] >= st.peek()) {
                st.pop();
            }

            if (st.isEmpty()) {
                map.put(nums2[i], -1);
            } else
                map.put(nums2[i], st.peek());

            st.push(nums2[i]);
            i--;
        }

        int[] ans = new int[nums1.length];

        for (int j = 0; j < nums1.length; j++) {
            ans[j] = map.get(nums1[j]);
        }

        return ans;
    }
}
