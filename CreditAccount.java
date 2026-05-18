package org.example;

public class CreditAccount extends Account{
    protected long limitCredit;

    public CreditAccount(long balans, long limitCredit) {
        super(balans);
        this.limitCredit = limitCredit;
    }

    @Override
    public boolean add(long amount) {
        if (this.balans + amount > 0) {
            return false;
        } else {
            this.balans += amount;
            return  true;
        }
    }

    @Override
    public boolean pay(long amount) {
        if (this.balans - amount < -limitCredit) {
            return false;
        } else {
            this.balans -= amount;
            return  true;
        }
    }

    @Override
    public long getBalans() {
        return super.getBalans();
    }
}
