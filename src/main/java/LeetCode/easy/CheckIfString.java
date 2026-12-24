package LeetCode.easy;

/**
 * 1961. Check If String Is a Prefix of Array
 * <p>
 * Given a string s and an array of strings words, determine whether s is a prefix string of words.
 * <p>
 * A string s is a prefix string of words if s can be made by concatenating the first k strings in words for some positive k no larger than words.length.
 * <p>
 * Return true if s is a prefix string of words, or false otherwise.
 */

public class CheckIfString {
    static void main() {
        CheckIfString checkIfString = new CheckIfString();
        System.out.println(checkIfString.isPrefixString("iloveleetcode", new String[]{"i", "love", "leetcode", "apples"}));
    }

    public boolean isPrefixString(String s, String[] words) {
        if (words == null || words.length == 0) {
            return false;
        }
        String result = "";
        for (String word : words) {
            if (result.isEmpty())
                result = word;
            else
                result = result.concat(word);

            if (s.equals(result))
                return true;
        }
        return false;
    }
}
