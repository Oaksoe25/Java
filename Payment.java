abstract class Payment {
    protected double amount;
    protected String transactionId;
    protected String status;

    public Payment(double amount) {
        this.amount = amount;
        this.transactionId = "TXN" + System.currentTimeMillis();
        this.status = "PENDING";
    }

    public abstract void processPayment();

    public String getTransactionId() {
        return transactionId;
    }

    public String getStatus() {
        return status;
    }
}