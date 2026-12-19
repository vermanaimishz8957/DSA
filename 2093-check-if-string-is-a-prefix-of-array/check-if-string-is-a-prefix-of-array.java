class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder curr = new StringBuilder();

        for (String word : words) {
            curr.append(word);

            if (curr.length() == s.length() && curr.toString().equals(s)) {
                return true;
            }
            if (curr.length() >= s.length()) {
                return false;
            }
        }

        return false;
    }
}
