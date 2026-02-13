public class MainBank {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(1000);

        acc.deposit(200);
        boolean ok = acc.withdraw(500);

        System.out.println("Withdraw success? " + ok);
        System.out.println("Balance = " + acc.getBalance());
    }
}
