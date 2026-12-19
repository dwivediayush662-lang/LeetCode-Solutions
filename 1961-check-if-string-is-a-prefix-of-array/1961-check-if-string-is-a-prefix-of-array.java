class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder current = new StringBuilder();

        for (String word : words) {
            current.append(word);

            if (current.toString().equals(s)) {
                return true;
            }

            if (current.length() > s.length()) {
                return false;
            }
        }
        return false;
    }
}