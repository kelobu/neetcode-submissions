class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder filtered = new StringBuilder();
        for(char ch : s.toCharArray()) {
            if(Character.isLetterOrDigit(ch)) {
                filtered.append(ch);
            }
        }
        return filtered.toString().equalsIgnoreCase(filtered.reverse().toString());
    }
}
