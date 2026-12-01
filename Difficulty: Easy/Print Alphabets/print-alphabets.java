// function should print the alphabets
// from c1 to c2 (space separated)
// No need to print the new line
// The new line will be printed by the
// driver's code.
class Solution {
    public static void alphabets(char c1, char c2) {
        // code here
        for (int i = c1 - 'a'; i <= c2 - 'a'; i++) {
            System.out.print((char) (i + 97) + " ");
        }
        
    }
}