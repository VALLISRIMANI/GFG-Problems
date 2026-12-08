import java.math.BigInteger;

class Solution {
    public static BigInteger fib(int n) {
        // code here
        if (n == 1 || n == 2) {
            return BigInteger.ONE;
        }

        BigInteger prev2 = BigInteger.ONE; // F(1)
        BigInteger prev1 = BigInteger.ONE; // F(2)
        BigInteger current = BigInteger.ONE;

        for (int i = 3; i <= n; i++) {
            current = prev1.add(prev2);
            prev2 = prev1;
            prev1 = current;
        }

        return current;
    }
}