package lab07;

public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner) {
        this.owner = owner;
    }

    public class Transaction
    {
        String description;
        double amount;

        public void print()
        {
            System.out.println(owner);
        }
    }
}
