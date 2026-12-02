class testClass implements in1 {
    public void display(int k) {
        // Add your code here.
        if (k < 2) {
            System.out.println(0);
            return;
        }

        boolean[] isPrime = new boolean[k + 1];
        for (int i = 2; i <= k; i++) {
            isPrime[i] = true;
        }

        for (int p = 2; (long) p * p <= k; p++) {
            if (isPrime[p]) {
                for (int multiple = p * p; multiple <= k; multiple += p) {
                    isPrime[multiple] = false;
                }
            }
        }

        int count = 0;
        for (int i = 2; i <= k; i++) {
            if (isPrime[i]) {
                count++;
            }
        }

        System.out.println(count);
    }
}