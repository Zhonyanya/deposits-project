package deposits.service;

import deposits.exception.InvalidDepositPeriodException;
import deposits.model.CompoundDeposit;
import deposits.model.Currency;
import deposits.model.Deposit;

public class DepositService {

    // Стандартное исключение NumberFormatException
    public double parseAmount(String input) {
        return Double.parseDouble(input);
    }

    // Стандартное исключение ArithmeticException
    public int calculateMonthlyContribution(double total, int months) {
        return (int) total / months;
    }

    // Собственное проверяемое исключение
    public Deposit createDeposit(double principal, double rate, double years,
                                 Currency currency, int compoundsPerYear)
            throws InvalidDepositPeriodException {
        if (years > 100) {
            throw new InvalidDepositPeriodException(
                    "Срок " + years + " лет превышает максимально допустимые 100 лет");
        }
        return new CompoundDeposit(principal, rate, years, compoundsPerYear, currency);
    }
}