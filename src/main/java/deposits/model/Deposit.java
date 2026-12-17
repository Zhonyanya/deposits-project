package deposits.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import deposits.exception.InvalidRateException;
import java.util.Objects;

// Указываем Jackson, что это полиморфный класс
// @type — служебное поле в JSON, чтобы Jackson знал, какой подкласс создавать
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = SimpleDeposit.class, name = "simple"),
        @JsonSubTypes.Type(value = CompoundDeposit.class, name = "compound")
})
public abstract class Deposit implements Comparable<Deposit> {
    private double principal;
    private double rate;
    private double years;
    private Currency currency;

    protected Deposit() {}

    public Deposit(double principal, double rate, double years, Currency currency) {
        if (principal <= 0)
        {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
        if (years <= 0)
        {
            throw new IllegalArgumentException("Срок должен быть положительным");
        }
        if (rate < 0 || rate > 1)
        {
            throw new InvalidRateException("Ставка " + rate + " вне диапазона [0;1]");
        }
        if (currency == null) {
            throw new IllegalArgumentException("Валюта не может быть null");
        }

        this.principal = principal;
        this.rate = rate;
        this.years = years;
        this.currency = currency;
    }

    public double getPrincipal() {
        return principal;
    }
    public double getRate()
    {
        return rate;
    }
    public double getYears() {
        return years;
    }
    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public void setYears(double years) {
        this.years = years;
    }

    public abstract double calculateFinalAmount();

    @Override
    public int compareTo(Deposit other) {
        return Double.compare(this.calculateFinalAmount(), other.calculateFinalAmount());
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{principal=" + principal +
                ", rate=" + rate + ", years=" + years +
                ", currency=" + currency.getCode() +
                ", finalAmount=" + String.format("%.2f", calculateFinalAmount()) + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Deposit deposit = (Deposit) obj;
        return Double.compare(deposit.principal, principal) == 0 &&
                Double.compare(deposit.rate, rate) == 0 &&
                Double.compare(deposit.years, years) == 0 &&
                deposit.currency == currency;
    }

    @Override
    public int hashCode() {
        return Objects.hash(principal, rate, years, currency);
    }
}