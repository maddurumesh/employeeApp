package employeeApp;

interface Payment {
	void pay(double amount);

	default void generateTransactionId() {
		String transactionId = "TXN" + System.currentTimeMillis();
		System.out.println("Transaction ID:" + transactionId);
	}
}

class UPIPayment implements Payment {
	private String upiId;

	public UPIPayment(String upiId) {
		this.upiId = upiId;
	}

	public void pay(double amount) {
		generateTransactionId();
		System.out.println("Paying " + amount + "via IPI ID:" + upiId);
		System.out.println("paymeny System is successfully");
	}
}

class CreditCardPayment implements Payment {
	private String cardNumber;

	public CreditCardPayment(String cardNumber) {
		this.cardNumber = cardNumber;
	}

	public void pay(double amount) {
		generateTransactionId();
		System.out.println(
				"Paying" + amount + "using credit card: ********" + cardNumber.substring(cardNumber.length() - 4));
		System.out.println("Payment Successfully");
	}

}

class NetBankingPayment implements Payment {
	private String bankName;

	public NetBankingPayment(String bankName) {
		this.bankName = bankName;
	}

	public void pay(double amount) {
		generateTransactionId();
		System.out.println("Paying " + amount + "using Net Banking from: " + bankName);
		System.out.println("Payment Successfully\n");
	}
}

public class MyThread {
	public static void main(String[] args) {
		Payment payment;
		payment = new UPIPayment("user@Upi");
		payment.pay(1500.00);
		payment = new CreditCardPayment("1234567654");
		payment.pay(2500.00);
		payment = new NetBankingPayment("HDFC Bank");
		payment.pay(3000.00);
	}
}
