package deposits.model;

public record DepositParams(double principal, double rate, double years)
        implements Comparable<DepositParams> {

    public DepositParams {
        if (principal <= 0)
        {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
        if (rate < 0 || rate > 1)
        {
            throw new IllegalArgumentException("Ставка вне диапазона [0;1]");
        }
        if (years <= 0)
        {
            throw new IllegalArgumentException("Срок должен быть положительным");
        }
    }

    @Override
    public int compareTo(DepositParams other) {
        return Double.compare(this.calculateSimpleAmount(), other.calculateSimpleAmount());
    }

    public double calculateSimpleAmount() {
        return principal * (1 + rate * years);
    }
}