package transaction;

public class Account {

    public String accountNumber;
    public double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }
        public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
}


/*package reports;

import transaction.Account;

public class TransactionReport {

    public void generateReport(Account a) {

        System.out.println("\nTransaction Report");

        System.out.println("Account Number: " + a.accountNumber);

        System.out.println("Balance: " + a.balance);
    }
}

import transaction.Account;
import reports.TransactionReport;

public class Main {

    public static void main(String[] args) {

        Account a = new Account("123456789", 5000);

        a.deposit(2000);

        a.withdraw(1000);

        TransactionReport r = new TransactionReport();

        r.generateReport(a);
    }
}*/