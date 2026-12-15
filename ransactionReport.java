package reports;

import transaction.Account;

public class ransactionReport {

    public void generateReport(Account a) {

        System.out.println("\nTransaction Report");

        System.out.println("Account Number: " + a.accountNumber);

        System.out.println("Balance: " + a.balance);
    }
}
