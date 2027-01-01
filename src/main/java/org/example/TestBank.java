package org.example;

public class TestBank {
    static void main() {
        Account test1 = new Account(
                "zhangsan", "123456789", 1000.0
        );
        System.out.println(test1.toString());
    }
}
