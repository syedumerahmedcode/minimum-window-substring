public class App {
    public static void main(String[] args) throws Exception {
        /**
         * Given two strings 's' and 't' of lengths 'm' and 'n' respectively, return the
         * minimun window substring of s such that each charcatger in t (including
         * duplicates) is included in the window. If there is no such substring, return
         * the empty string "".
         * 
         * The test cases will be generated such that the answer is unique.
         * A substraing is a contiguous sequence of character within the string.
         * 
         * input: "ADOBECODEBANC"
         * t="ABC"
         * Output: "BANC"
         * Explanation: The minimun windolw substring "BANC" includes "A", "B" and "C"
         * from string t.
         * 
         * input: "a"
         * t="a"
         * Output: "a"
         * Explanation: The entire string s is in the minimum window.
         * 
         * input: "a"
         * t="aa"
         * Output: ""
         * Explanation: Both "a"'s from t must be included in the window.
         * 
         * 
         */
        System.out.println("Hello, World!");
        String s = "ADOBECODEBANC";
        String t = "ABC";
        Solution solution = new Solution();
        String result = solution.minWindow(s, t);
        System.out.println("The given String 's' is " + s + " and the given t is: " + t
                + ". The minimum sliding window is: " + result);
    }
}
