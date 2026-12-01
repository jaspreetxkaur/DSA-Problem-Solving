// Title: Longest Substring Without Repeating Characters
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/longest-substring-without-repeating-characters/

import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int maxLen = 0;

        for(int right = 0; right < s.length(); right++) {

            while(set.contains(s.charAt(right))) {
