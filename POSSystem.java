import java.util.*;

class POSSystem {

    private List<Payment> history = new ArrayList<>();

    public void processOrder(Payment payment, Notification notification) {
        try {
            payment.processPayment();

            String message = "Transaction " + payment.getTransactionId()
                    + " is " + payment.getStatus();

            notification.send(message);

            history.add(payment);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void showHistory() {
        for (Payment p : history) {
            System.out.println(p.getTransactionId() + " - " + p.getStatus());
        }
    }
}