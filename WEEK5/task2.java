interface Payment {

    void pay();

    void showPaymentDetails();
}

class UPIPayment implements Payment {

    public void pay() {
        System.out.println("Payment completed using UPI.");
    }

    public void showPaymentDetails() {
        System.out.println("Payment Method: UPI");
        System.out.println("Transaction ID: UPI12345");
    }
}

class CardPayment implements Payment {

    public void pay() {
        System.out.println("Payment completed using Debit Card.");
    }

    public void showPaymentDetails() {
        System.out.println("Payment Method: Debit Card");
        System.out.println("Card Number: XXXX-XXXX-XXXX-1234");
    }
}

public class task2 {

    public static void main(String[] args) {

        Payment upi = new UPIPayment();
        Payment card = new CardPayment();

        System.out.println("UPI Payment Details");
        upi.pay();
        upi.showPaymentDetails();

        System.out.println("\nCard Payment Details");
        card.pay();
        card.showPaymentDetails();
    }
}