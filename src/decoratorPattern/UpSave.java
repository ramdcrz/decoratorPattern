package decoratorPattern;

public class UpSave implements BankAccountDecorator {
    private BankAccount bankAccount;

    private static final String ACCOUNT_TYPE = "UpSave";
    private static final double INTEREST_RATE = 0.040; // 4.0%
    private static final String ADDITIONAL_BENEFIT = "With Insurance";

    public UpSave(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    // Method from BankAccountDecorator interface
    @Override
    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    // OVERRIDDEN methods (UpSave-specific logic)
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
        return bankAccount.showBenefits() + ", " + ADDITIONAL_BENEFIT;
    }

    @Override
    public double computeBalanceWithInterest() {
        return bankAccount.getBalance() + (bankAccount.getBalance() * INTEREST_RATE);
    }

    @Override
    public double getBalance() {
        return bankAccount.getBalance();
    }

    @Override
    public String showInfo() {
        return bankAccount.showInfo();
    }
}