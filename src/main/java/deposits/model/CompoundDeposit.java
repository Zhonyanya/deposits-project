package deposits.model;

import java.util.Objects;

public class CompoundDeposit extends Deposit {
    private int compoundsPerYear;

    public CompoundDeposit() {}

    public CompoundDeposit(double principal, double rate, double years, int compoundsPerYear, Currency currency) {
        super(principal, rate, years, currency);
        if (compoundsPerYear <= 0)
        {
            throw new IllegalArgumentException("Количество начислений должно быть положительным");
        }
        this.compoundsPerYear = compoundsPerYear;
    }

    public int getCompoundsPerYear()
    {
        return compoundsPerYear;
    }

    @Override
    public double calculateFinalAmount() {
        double n = compoundsPerYear;
        return getPrincipal() * Math.pow((1 + getRate() / n), (n * getYears()));
    }

    @Override
    public String toString() {
        return "CompoundDeposit{principal=" + getPrincipal() +
                ", rate=" + getRate() + ", years=" + getYears() +
                ", compoundsPerYear=" + compoundsPerYear +
                ", currency=" + getCurrency().getCode() +
                ", finalAmount=" + String.format("%.2f", calculateFinalAmount()) + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj))
        {
            return false;
        }
        CompoundDeposit that = (CompoundDeposit) obj;
        return compoundsPerYear == that.compoundsPerYear;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), compoundsPerYear);
    }
}