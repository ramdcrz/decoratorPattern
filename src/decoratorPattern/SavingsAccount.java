package decoratorPattern;

public class SavingsAccount implements BankAccount {
    private int accountNumber;
    private String accountName;
    private double balance;

    private static final String ACCOUNT_TYPE = "Savings Account";
    private static final double INTEREST_RATE = 0.01; // 1%
    private static final String BENEFITS = "Standard Savings Account";

    // Setters (Allowed as per instruction)
    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Getters (Allowed as per instruction)
    @Override
    public double getBalance() {
        return balance;
    }

    // Methods from BankAccount interface
    @Override
    public String showAccountType() {
        return ACCOUNT_TYPE;
    }

    @Override
    public double getInterestRate() {
        return INTEREST_RATE;
    }

    @Override
    public String showBenefits() {
        return BENEFITS;
    }

    @Override
    public double computeBalanceWithInterest() {
        return this.balance + (this.balance * INTEREST_RATE);
    }

    @Override
    public String showInfo() {
        return "Account number: " + this.accountNumber +
                "\nAccount name: " + this.accountName +
                "\nBalance: " + this.balance;
    }
}