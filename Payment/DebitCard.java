public class DebitCard extends Card implements PaymentMethod {
    public DebitCard(String cardNo, String name) {
        super(cardNo, name);
    }

    public void pay() {
        System.out.println("Making Payment via Debit Card");
    }
}