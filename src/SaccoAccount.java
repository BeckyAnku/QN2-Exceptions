public class SaccoAccount {
    private String memberName;
    private double savingsBalance;

    public SaccoAccount(String memberName, double savingsBalance) {
        this.memberName = memberName;
        this.savingsBalance = savingsBalance;
    }

    public void withdraw(double money) throws InsufficientFundsException {
        if (savingsBalance < money) {
            throw new InsufficientFundsException("Balance is too low for this SACCO withdrawal.");
        }

        savingsBalance = savingsBalance - money;
    }

    public double getSavingsBalance() {
        return savingsBalance;
    }

    public String getMemberName() {
        return memberName;
    }
}
