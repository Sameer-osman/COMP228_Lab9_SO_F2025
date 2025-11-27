package bank;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {

        HashSet<Account> accounts = new HashSet<>();
        Scanner sc = new Scanner(System.in);

        double balance = 0;

        // 5 credits
        System.out.println("Enter 5 credit amounts:");
        for(int i=0; i<5; i++) {
            double amt = sc.nextDouble();
            accounts.add(new Account("user", amt, "credit"));
            balance += amt;
        }

        // 3 debits
        System.out.println("Enter 3 debit amounts:");
        for(int i=0; i<3; i++) {
            double amt = sc.nextDouble();
            accounts.add(new Account("user", amt, "debit"));
            balance -= amt;
        }

        System.out.println("Total transactions: " + accounts.size());
        System.out.println("Balance: " + balance);

        // iterate
        System.out.println("Transaction list:");
        Iterator<Account> it = accounts.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }

        // try duplicate
        accounts.add(new Account("user", 100, "credit"));
        System.out.println("After duplicate test: " + accounts.size());
    }
}
