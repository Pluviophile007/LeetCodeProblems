package com.leetcode.problems.topic.array.KadanesAlgorithm;

import java.util.*;

/**
 * LeetCode 3
 */
public class LongestSubstring {
    public static int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;
        int right;
        for (right = 0; right < s.length(); right++) {
// Remove duplicate characters
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
// Add current character
            set.add(s.charAt(right));
// Update maximum length
            maxLength = Math.max(maxLength, right - left + 1);
            for (int i = left; i < right; i++)
                System.out.print(s.charAt(i));
            System.out.println();
        }
//        for (int i = left; i < right; i++)
//            System.out.print(s.charAt(i));
//        System.out.println();
        return maxLength;
    }

    public static void main(String[] args) {
        String s = "abcabcbb";
        String str = "abcdefa";
        System.out.println(runMyFn(s));
        System.out.println(runMyFn(str));
    }

    public static int runMyFn(String str)
    {
        int left = 0;
        int right = 0;
        int maxLength = 0;
        Set<Character> set = new HashSet<>();

        for(right = 0; right < str.length(); right++)
        {
            char ch = str.charAt(right);

            while (set.contains(ch))
            {
                set.remove(str.charAt(left));
                left++;
            }

            set.add(ch);
            maxLength = Math.max(maxLength, right - left+1);

        }
        return maxLength;

    }
}
