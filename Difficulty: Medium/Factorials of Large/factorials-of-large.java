class Solution {
    public ArrayList<Integer> factorial(int n) {
        // code here
        ArrayList<Integer> digits = new ArrayList<>();
        digits.add(1);

        for (int multiplier = 2; multiplier <= n; multiplier++) {
            int carry = 0;
            for (int i = 0; i < digits.size(); i++) {
                int product = digits.get(i) * multiplier + carry;
                digits.set(i, product % 10);
                carry = product / 10;
            }
            while (carry > 0) {
                digits.add(carry % 10);
                carry /= 10;
            }
        }

        Collections.reverse(digits);
        return digits;
    }
}