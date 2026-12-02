class BankAccount {
    // Code Here
    private int id;
    private long balance;
    public static long totalDeposits = 0;
    
    BankAccount(int id) {
        // Code Here
        this.id = id;    
        this.balance = 0;
    }

    void deposit(int amount) {
        // Code Here
        this.balance += amount;
        totalDeposits += amount;
    }

    int getBalance() {
        // Code Here
        return (int) this.balance;
    }

    static int getTotalDeposits() {
        // Code Here
        return (int) totalDeposits;
    }
}