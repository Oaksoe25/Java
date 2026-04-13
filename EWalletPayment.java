class EWalletPayment extends Payment {

    public EWalletPayment(double amount) {
        super(amount); // VERY IMPORTANT
    }

    public void processPayment() {
        System.out.println("E-Wallet payment: $" + amount);
        status = "SUCCESS";
    }
}