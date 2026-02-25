package in.ashokit;

public class BillCollector 
{
	
	// this is variable
	private IPayment iPayment;

	public BillCollector() {
		super();
		// TODO Auto-generated constructor stub
	}

	public BillCollector(IPayment iPayment) {
		System.out.println("BillCOllector :: param Constructor");
		
		
		
		this.iPayment = iPayment;
	}

	// setter method used to set value to variable

	/*
	 * public void setiPayment(IPayment iPayment) {
	 * System.out.println("setPayment() :: executed"); this.iPayment = iPayment; }
	 */

	public void collectpay(double amount) {
		// logic
		System.out.println("Injected "+iPayment.getClass().getName());
		String status = iPayment.pay(amount);

		System.out.println(status);
	}

}
