package org.example;

public class Main {
    public static void main(String[] args) {
        BankAcc account = new BankAcc();

        Runnable task = () -> {
            synchronized (account) {
                account.performTransaction(100);
                System.out.println("Balance = " + account.getBalance1());
            }
        };

        for (int i = 0; i < 10; i++) {
            new Thread(task).start();
        }
    }
}