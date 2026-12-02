@FunctionalInterface
interface Square {
    int calculate(int n);
}
class Solution {
    public static int square(int n) {
        // code here
        Square sq = x -> x * x;
        return sq.calculate(n);
    }
}