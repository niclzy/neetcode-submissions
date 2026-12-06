public class Solution {
    public int longestConsecutive(int[] nums) {
        int longest = 0;
        Set<Integer> hash = new HashSet<>();
        for (int num : nums) {
            hash.add(num);
        }

        for (int num : hash) {
            if (!hash.contains(num - 1)) {
                int length = 1;
                while (hash.contains(num + length)) {
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }

        return longest;
    }
}