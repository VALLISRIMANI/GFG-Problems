class Solution {
    public String trim(String s1) {
        // code here
        return s1.trim();
    }

    public int exists(String s1, String s2) {
        // code here
        return s1.indexOf(s2);
    }

        
    public String titleIt(String s1) {
        // code here
        if (s1 == null || s1.isEmpty()) {
            return s1;
        }
    
        StringBuilder result = new StringBuilder(s1.length());
        boolean capitalizeNext = true;
    
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            if (Character.isWhitespace(ch)) {
                result.append(ch);
                capitalizeNext = true;
            } else if (capitalizeNext) {
                result.append(Character.toUpperCase(ch));
                capitalizeNext = false;
            } else {
                result.append(ch);
            }
        }
    
        return result.toString();
    }
        
    public String casesSwap(String s1) {
        // code here
        if (s1 == null || s1.isEmpty()) {
            return s1;
        }
        
        StringBuilder result = new StringBuilder();
        
        for (char ch : s1.toCharArray()) {
            if (Character.isUpperCase(ch)) result.append(Character.toLowerCase(ch));
            else if (Character.isLowerCase(ch)) result.append(Character.toUpperCase(ch));
            else result.append(ch);
        }
        
        return result.toString();
    }
}