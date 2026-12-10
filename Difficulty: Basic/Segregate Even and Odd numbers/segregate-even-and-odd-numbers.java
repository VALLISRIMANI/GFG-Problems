import java.util.stream.IntStream;

class Solution {
    void segregateEvenOdd(int arr[]) {
        // code here
        int[] evens = Arrays.stream(arr)
                        .filter(n -> n % 2 == 0)
                        .sorted()
                        .toArray();

        int[] odds = Arrays.stream(arr)
                .filter(n -> n % 2 != 0)
                .sorted()
                .toArray();

        int[] sorted = IntStream.concat(Arrays.stream(evens), Arrays.stream(odds)).toArray();
        System.arraycopy(sorted, 0, arr, 0, arr.length);
    }
}