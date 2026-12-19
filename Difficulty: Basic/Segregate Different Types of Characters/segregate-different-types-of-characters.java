class Solution {
    public String[] splitString(String s) {
        // code here
        String letters = "";
        String digits = "";
        String specials = "";

        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) {
                letters += c;
            } else if (Character.isDigit(c)) {
                digits += c;
            } else {
                specials += c;
            }
        }

        if (letters.isEmpty()) letters = "-1";
        if (digits.isEmpty()) digits = "-1";
        if (specials.isEmpty()) specials = "-1";

        return new String[] {letters, digits, specials};
    }
}
