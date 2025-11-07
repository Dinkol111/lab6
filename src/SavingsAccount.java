
public class SavingsAccount extends BankAccount {
private double rate =.025;
private int savingsNumber= 0;
private String accountNumber;

public SavingsAccount(String name, double amount) {
	super(name,amount);
	this.accountNumber = super.getAccountNumber().concat("-"+this.savingsNumber);
}
public SavingsAccount(SavingsAccount oldAccount, double amount) {
	super(oldAccount,amount);
    this.savingsNumber = oldAccount.savingsNumber + 1;
	this.accountNumber = super.getAccountNumber().concat("-"+this.savingsNumber);
}
public void postInterest() {
	double monthlyInterest = getBalance() * (rate / 12);
    setBalance(getBalance() + monthlyInterest);
    }
public String getAccountNumber() {
	return accountNumber;
}

}
