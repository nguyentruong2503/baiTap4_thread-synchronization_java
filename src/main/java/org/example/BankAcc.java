package org.example;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAcc {
    private int balance = 1000;

    //Dùng synchronized
//    public synchronized void performTransaction(int amount) {
//        int tmp = balance;
//        tmp += amount;
//        balance = tmp;
//    }

    //Dùng ReentrantLock
//    private final Lock lock = new ReentrantLock();
//
//    public void performTransaction(int amount) {
//        lock.lock();
//        try {
//            balance += amount;
//        } finally {
//            lock.unlock();
//        }
//    }

//    public int getBalance() {
//        return balance;
//    }

    //Dùng AtomicInteger
    private final AtomicInteger balance1 = new AtomicInteger(1000);

    public void performTransaction(int amount) {
        balance1.addAndGet(amount);
    }

    public AtomicInteger getBalance1() {
        return balance1;
    }
}
