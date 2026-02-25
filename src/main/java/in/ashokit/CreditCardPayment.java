package in.ashokit;

public class CreditCardPayment implements IPayment 
{
	
    public CreditCardPayment() {
		System.out.println("CreditCardPayment::Constructor");
	}

	public String pay(double amount) {
        return "Credit Card payment of ₹" + amount + " successful";
    }
}
