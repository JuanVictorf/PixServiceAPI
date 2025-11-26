package com.financepix.pixservicerest.domain.model;

import com.financepix.pixservicerest.domain.exception.WalletException;

import java.math.BigDecimal;
import java.util.Objects;

public class Wallet {

    private final String id;
    private BigDecimal balance;

    public Wallet(String id, BigDecimal balance) {
        this.id = id;
        this.balance = balance != null ? balance : BigDecimal.ZERO;
    }

    public String getId() {
        return id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void deposit(BigDecimal amount){
        validateAmount(amount);
        this.balance = this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount){
        validateAmount(amount);

        if(this.balance.compareTo(amount) < 0){
            throw new WalletException("Insufficient balance");
        }

        this.balance = this.balance.subtract(amount);
    }

    private void validateAmount(BigDecimal amount){
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new WalletException("Value operation incorrect");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Wallet wallet = (Wallet) o;
        return Objects.equals(id, wallet.id) && Objects.equals(balance, wallet.balance);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, balance);
    }
}
