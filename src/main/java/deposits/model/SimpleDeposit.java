package deposits.model;

import java.util.Objects;
import deposits.model.Currency;

public class SimpleDeposit extends Deposit {

    public SimpleDeposit() {}

    public SimpleDeposit(double principal, double rate, double years, Currency currency) {
        super(principal, rate, years, currency);
    }

    @Override
    public double calculateFinalAmount() {
        return getPrincipal() * (1 + getRate() * getYears());
    }

    @Override
    public String toString() {
        return "SimpleDeposit{principal=" + getPrincipal() +
                ", rate=" + getRate() + ", years=" + getYears() +
                ", currency=" + getCurrency().getCode() +
                ", finalAmount=" + String.format("%.2f", calculateFinalAmount()) + "}";
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getCurrency());
    }
}