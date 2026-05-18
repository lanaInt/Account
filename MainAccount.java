package org.example;

public class MainAccount {
    public static void main(String[] args) {
        SimpleAccount simpleAccount = new SimpleAccount (200_000);
        CreditAccount creditAccount = new CreditAccount (8_000,10_000);
        simpleAccount.transfer(creditAccount,50_000);
        System.out.println(simpleAccount.getBalans());
        System.out.println(creditAccount.getBalans());

        simpleAccount.transfer(simpleAccount,1_000);
        System.out.println(simpleAccount.getBalans());
        System.out.println(creditAccount.getBalans());

    }
}
