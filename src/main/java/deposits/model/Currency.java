package deposits.model;

public enum Currency {
    RUB("RUB", 1.0),
    USD("USD", 92.5),
    EUR("EUR", 100.2);

    private final String code;
    private final double exchangeRate;

    Currency(String code, double exchangeRate) {
        this.code = code;
        this.exchangeRate = exchangeRate;
    }

    public String getCode() { return code; }
    public double getExchangeRate() { return exchangeRate; }

    public double toRubles(double amount) {
        return amount * exchangeRate;
    }
}
