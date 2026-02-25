package in.ashokit;

public class DebitCardPayment implements IPayment 
{
	public DebitCardPayment() {
		System.out.println("DebitCardPayment::Constructor");
	}

    public String pay(double amount) {
        return "Debit Card payment of ₹" + amount + " successful";
    }
}
