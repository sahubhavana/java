
class Solution {
    public int maxVowels(String s, int k) {

        int count = 0;
        int max = 0;

        // First window
        for(int i = 0; i < k; i++) {
            if(isVowel(s.charAt(i))) {
                count++;
            }
        }

        max = count;

        // Remaining windows
        for(int i = k; i < s.length(); i++) {

            // Remove outgoing character
            if(isVowel(s.charAt(i-k))) {
                count--;
            }

            // Add incoming character
            if(isVowel(s.charAt(i))) {
                count++;
            }

            max = Math.max(max, count);

            if(max == k) {
                return k;
            }
        }

        return max;
    }

    public boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' ||
               ch == 'i' || ch == 'o' ||
               ch == 'u';
    }
}
