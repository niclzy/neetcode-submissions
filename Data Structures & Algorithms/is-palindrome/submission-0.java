class Solution {
    public boolean alpNumChecker(char c) {
        return (c >= 'A' && c <= 'Z' ||
                c >= 'a' && c <= 'z' ||
                c >= '0' && c <= '9');
    }

    public boolean isPalindrome(String s) {
        int front = 0, back = s.length() - 1;

        while (front < back) {
            while (front < back && !alpNumChecker(s.charAt(front))) {
                front++;
            }
            while (back > front && !alpNumChecker(s.charAt(back))) {
                back--;
            }

            if (Character.toLowerCase(s.charAt(front)) != Character.toLowerCase(s.charAt(back))) {
                return false;
            }

            front++;
            back--;
        }    

        return true;
    }
}
