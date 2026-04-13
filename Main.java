public class Main {
    public static void main(String[] args) {

        POSSystem pos = new POSSystem();

        Payment p1 = new CashPayment(100);
        Payment p2 = new EWalletPayment(200);
        Payment p3 = new BankTransferPayment(300);

        Notification email = new EmailNotification();
        Notification sms = new SMSNotification();
        Notification push = new PushNotification();

        pos.processOrder(p1, email);
        pos.processOrder(p2, sms);
        pos.processOrder(p3, push);

        System.out.println("\nHistory:");
        pos.showHistory();
    }
}