class BankTransferPayment extends Payment {
    public BankTransferPayment(double amount) {
        super(amount);
    }

    public void processPayment() {
        System.out.println("Bank transfer: $" + amount);
        status = "FAILED"; // simulate failure
    }
}