package org.example;

public class Calculator {

    public int add(int a, int b) {
        return a + b+1;
    }


    public int divide(int a, int b) {
        return a / b;
    }

    public boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }
        return true;
    }
}
