package PR1.week03.tutorial.objects;

public class BankAccount {
	// fields/ attributes
	private double balance = 0.0;
	private String holderName;
	private int transactions = 0;
	private double interestRate;

	// constructors
	public BankAccount(String holderName) {
		this.holderName = holderName;
//		this.balance = 0.0;
//		this.transactions = 0;
	}
	public BankAccount(String holderName, double interestRate){
		this.holderName = holderName;
		this.interestRate = interestRate;
//		this.balance = 0.0;
//		this.transactions = 0;
	}

	// getters
	public double getBalance() {
		return this.balance;
	}

	public String getHolderName() {
		return this.holderName;
	}

	public int getTransactions() {
		return this.transactions;
	}

	public double getInterestRate() {
		return this.interestRate;
	}

	// setters
	public void setBalance(double balance) {
		this.balance = balance;
	}

	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}

	public void setTransactions(int transactions) {
		this.transactions = transactions;
	}

	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}

	// validators

	// other methods
	public void deposit(double amount) {
		this.balance += amount;
		transactions++;
	}
	public void withdraw(double amount) {
		this.balance -= amount;
		transactions++;
	}
	public void monthlyFee() {
		this.withdraw(10);
	}

	public void transfer(BankAccount other, double amount){
		if (this.balance < amount + 0.5) {
			System.out.println("Insufficient amount of money!");
		}else{
			this.withdraw(amount);
			other.deposit(amount);
			this.withdraw(0.5);
		}
	}

	// toString
//	public String toString(){
//		return "BankAccount[holderName="+this.getHolderName()+", balance="+this.getBalance()+", interestRate="+this.getInterestRate()+", transactions="+this.getTransactions()+"]";
//	}

	public String toString(){
		return this.getHolderName()+", " + (this.getBalance() < 0 ? "-$" : "$") + Math.abs(this.getBalance());
	}

	// comparators
}
