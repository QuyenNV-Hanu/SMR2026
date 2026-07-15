package PR1.week03.tutorial.objects;

public class BankAccountDemo {
	public static void main(String[] args) {
		BankAccount benson = new BankAccount("Benson");
		benson.setBalance(117.25);
		BankAccount mathew = new BankAccount("Mathew");
		mathew.setBalance(-50);
		benson.transfer(mathew, 32);
		System.out.println(benson);
		System.out.println(mathew);
	}
}
