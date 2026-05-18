package org.example;

public class SimpleAccount extends Account{
    @Override
    public boolean add(long amount) {
        this.balans += amount;
        return true;
    }

    public SimpleAccount(long balans) {
        super(balans);
    }

    @Override
    public boolean pay(long amount) {
        if (this.balans - amount >= 0) {
            this.balans -= amount;
            return true;
        }
        return false;
    }


    @Override
    public long getBalans() {
        return super.getBalans();
    }
}
