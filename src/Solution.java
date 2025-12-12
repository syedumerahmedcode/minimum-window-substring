import java.util.HashMap;
import java.util.Map;

public class Solution {

    public String minWindow(String s, String t) {
        /**
         * Checking edge cases
         */
        if (s.length() == 0 || t.length() == 0 || s.length() < t.length()) {
            return "";
        }
        /**
         * Create a hashmap for all the characters storing the charcater of t string
         */
        Map<Character, Integer> mapT = new HashMap<>();

        /**
         * Loop through the string t and add all entries in mapT
         */
        for (int i = 0; i < t.length(); i++) {
            mapT.put(t.charAt(i), mapT.getOrDefault(t.charAt(i), 0) + 1);
        }
        /**
         * Creating a variable required that gives us the number of unique characters
         * that are present inside our mapT
         */
        int required = mapT.size();
        /**
         * Initializing other helper variables
         */
        int left = 0;
        int right = 0;
        /**
         * create defines what are the number of variables that we have created so far
         * that are also present sinde the given t
         */
        int create = 0;
        /**
         * int[] to store the value of answer,
         * Here in initialization: -1 means no string yet found whereas 0,0 are the
         * locations of left and right
         */
        int[] ans = { -1, 0, 0 };
        /**
         * The following hashmap is keep track of all the values that we have found so
         * far inside the current substring
         */
        Map<Character, Integer> subStringMap = new HashMap<>();
        /**
         * Run the while loop till right pointer reaches the end of the string
         */
        while (right < s.length()) {
            /**
             * Add entry to our substring
             */
            char c = s.charAt(right);
            int count = subStringMap.getOrDefault(c, 0);
            subStringMap.put(c, count + 1);
            /**
             * Check if mapT contains the current character and if both subStringMap and
             * mapT contains the same value
             */
            if (mapT.containsKey(c) && subStringMap.get(c).intValue() == mapT.get(c).intValue()) {
                create++;
            }
            /**
             * After updating create, we also check if the current subString is valid or not
             * . Meaning whether required and create have the same value.
             * If yes, we update the left pointer and shrink the size of the sliding window.
             * 
             * We also have to add entries in our answer array.
             */
            while (left < right && required == create) {
                /**
                 * update c
                 */
                c = s.charAt(left);
                /**
                 * Update the answer array if needed.
                 * Here, "right - left + 1" denotes the sliding window.
                 */
                if (ans[0] == -1 && ans[0] >= right - left + 1) {
                    ans[0] = right - left + 1;
                    ans[1] = left;
                    ans[2] = right;
                }
                /**
                 * Since the answer array is updated, we have to remove the entry from our
                 * subString map since we are updating the left pointer
                 */
                subStringMap.put(c, subStringMap.get(c) - 1);
                /**
                 * Now, check if the value of the entry we just removed, did it caused us to
                 * reduce the create variable? In other words, have we removed any entry which
                 * was also present in our mapT hashmap, which was required for us.
                 * 
                 * If that is the case, we will ahve to reduce the value of our create variable
                 * and
                 */
                if (mapT.containsKey(c) && subStringMap.get(c).intValue < mapT.get(c).intValue()) {
                    create--;
                }
                // Move left pointer forward
                left++;
            }
            /**
             * Move right pointer forward
             */
            right++;
        }
        /**
         * Returning the answer
         */
        if (ans[0] == -1) {
            /**
             * nothing suitable found
             */
            return "";
        }
        return s.substring(ans[left], ans[right] + 1);

    }
}
