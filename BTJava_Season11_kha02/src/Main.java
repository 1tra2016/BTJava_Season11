public class Main {
    public static void main(String[] args) {

        Payment[] payments = new Payment[3];
        payments[0] = new CashPayment(100000);
        payments[1] = new CreditCardPayment(200000);
        payments[2] = new EWalletPayment(150000);

        for (Payment payment : payments) {
            payment.pay();

            if (payment instanceof Refundable) {
                ((Refundable) payment).refund();
            }
            System.out.println("---------------------");
        }
    }
}
