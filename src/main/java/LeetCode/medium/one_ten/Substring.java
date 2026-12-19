package LeetCode.medium.one_ten;

import java.util.HashSet;
import java.util.Set;

public class Substring {
    static void main() {
        System.out.println(new Substring().lengthOfLongestSubstring("pwwkew"));
    }

    public int lengthOfLongestSubstring(String s) {

        if (s.isEmpty() || s.length() == 1) {
            return s.isEmpty() ? 0 : 1;
        }

        char[] ar = s.toCharArray();
        int left = 0;
        Set<Character> set = new HashSet<>();
        int maxCount = 1;
        for (int right = 0; right < ar.length; right++) {

            while (!set.add(ar[right])) {
                set.remove(ar[left]);
                left++;
            }

            maxCount = Math.max(maxCount, right - left + 1);
        }
        return maxCount;

    }
}
