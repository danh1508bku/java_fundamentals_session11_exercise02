public class EWalletPayment extends Payment implements Refundable{
    public EWalletPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Paying by E-Wallet");
    }

    @Override
    public void refund() {
        System.out.println("Refunding to E-Wallet");
    }
}
