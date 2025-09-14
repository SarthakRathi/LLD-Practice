public class Client {
    public static void main(String[] args) {
        PaymentService ps = new PaymentService();
        ps.addPaymentMethod("SarthakDC", new DebitCard("1234", "Sarthak"));
        ps.addPaymentMethod("SarthakCC", new CreditCard("5678", "Sarthak"));
        ps.addPaymentMethod("SarthakUPI", new UPI("9999"));
        ps.addPaymentMethod("SarthakWallet", new Wallet());

        ps.makePayment("SarthakDC");
        ps.makePayment("SarthakCC");
        ps.makePayment("SarthakUPI");
        ps.makePayment("SarthakWallet");
    }
}
