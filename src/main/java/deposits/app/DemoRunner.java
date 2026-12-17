package deposits.app;

import deposits.exception.InvalidDepositPeriodException;
import deposits.exception.InvalidRateException;
import deposits.model.CompoundDeposit;
import deposits.model.Currency;
import deposits.model.Deposit;
import deposits.model.DepositParams;
import deposits.model.SimpleDeposit;
import deposits.service.DepositService;

import java.util.Arrays;

public class DemoRunner {

    public static void demoAbstractClass() {
        System.out.println("-----Демонстрация абстрактного класса и наследников-----");
        Deposit demo = new CompoundDeposit(10000, 0.1, 2, 12, Currency.RUB);
        System.out.println("Ссылка типа Deposit хранит объект CompoundDeposit:");
        System.out.println("  " + demo);
        System.out.println();

        Deposit[] deposits = new Deposit[4];
        deposits[0] = new SimpleDeposit(10000, 0.1, 2, Currency.RUB);
        deposits[1] = new SimpleDeposit(20000, 0.05, 3, Currency.USD);
        deposits[2] = new CompoundDeposit(10000, 0.1, 2, 12, Currency.RUB);
        deposits[3] = new CompoundDeposit(10000, 0.1, 2, 4, Currency.EUR);

        System.out.println("Массив типа Deposit[] содержит объекты разных наследников:");
        double totalSum = 0;
        for (Deposit d : deposits) {
            System.out.println("  " + d);
            totalSum += d.calculateFinalAmount();
        }
        System.out.println();
        System.out.println("Общая сумма всех вкладов: " + String.format("%.2f", totalSum));
    }

    public static void demoComparable() {
        System.out.println("-----Демонстрация Comparable (сортировка по итоговой сумме)-----");
        Deposit[] deposits = new Deposit[4];
        deposits[0] = new SimpleDeposit(10000, 0.1, 2, Currency.RUB);
        deposits[1] = new SimpleDeposit(20000, 0.05, 3, Currency.USD);
        deposits[2] = new CompoundDeposit(10000, 0.1, 2, 12, Currency.RUB);
        deposits[3] = new CompoundDeposit(10000, 0.1, 2, 4, Currency.EUR);

        System.out.println("До сортировки:");
        for (Deposit d : deposits) System.out.println("  " + d);
        Arrays.sort(deposits);
        System.out.println("\nПосле сортировки (по возрастанию итоговой суммы):");
        for (Deposit d : deposits) System.out.println("  " + d);
    }

    public static void demoEnumAndRecord() {
        System.out.println("-----Демонстрация enum и record-----");
        System.out.println("Валюты:");
        for (Currency c : Currency.values()) {
            System.out.println("  " + c.getCode() + " — курс: " + c.getExchangeRate());
        }
        System.out.println();

        DepositParams[] paramsArray = {
                new DepositParams(10000, 0.1, 2),
                new DepositParams(20000, 0.05, 3),
                new DepositParams(15000, 0.08, 2)
        };
        System.out.println("До сортировки:");
        for (DepositParams p : paramsArray) System.out.println("  " + p);
        Arrays.sort(paramsArray);
        System.out.println("\nПосле сортировки:");
        for (DepositParams p : paramsArray) System.out.println("  " + p);
    }

    public static void demoExceptions() {
        System.out.println("-----Демонстрация исключений-----");
        DepositService service = new DepositService();

        System.out.println("\n[1] NumberFormatException (стандартное)");
        try {
            service.parseAmount("1000руб");
        } catch (NumberFormatException e) {
            System.out.println("  Поймано: " + e.getMessage());
        }

        System.out.println("\n[2] ArithmeticException (стандартное)");
        try {
            service.calculateMonthlyContribution(12000, 0);
        } catch (ArithmeticException e) {
            System.out.println("  Поймано: " + e.getMessage());
        }

        System.out.println("\n[3] InvalidRateException (собственное, непроверяемое)");
        try {
            new SimpleDeposit(10000, 1.5, 2, Currency.RUB);
        } catch (InvalidRateException e) {
            System.out.println("  Поймано: " + e.getMessage());
        }

        System.out.println("\n[4] InvalidDepositPeriodException (собственное, проверяемое)");
        try {
            service.createDeposit(10000, 0.1, 150, Currency.RUB, 12);
        } catch (InvalidDepositPeriodException e) {
            System.out.println("  Поймано: " + e.getMessage());
        }

        System.out.println("\nВсе исключения обработаны, программа продолжает работу.");
    }
}