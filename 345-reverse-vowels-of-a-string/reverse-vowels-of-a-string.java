class Solution {
    public String reverseVowels(String s) {
        Set<Character> vowelSet = new HashSet<>(Arrays.asList('A', 'E', 'I', 'O', 'U', 'a', 'e', 'i', 'o', 'u'));
        char[] charArray = s.toCharArray();
        int left = 0, right = charArray.length - 1; 
         
        while (left < right) {
            while (left < right && !vowelSet.contains(charArray[left])) left++;
            while (left < right && !vowelSet.contains(charArray[right])) right--;

            if (left < right) {
                char temp = charArray[left];
                charArray[left] = charArray[right];
                charArray[right] = temp;
                left++;
                right--;
            } 
        }

        return new String(charArray);
    }
}