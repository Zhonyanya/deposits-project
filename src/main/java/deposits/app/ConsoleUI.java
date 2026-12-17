package deposits.app;

import deposits.model.Currency;
import deposits.model.Deposit;
import deposits.model.SimpleDeposit;
import deposits.model.CompoundDeposit;
import deposits.service.DepositRepository;

import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final Scanner scanner;
    private final DepositRepository repository;
    private final List<Deposit> deposits;

    public ConsoleUI(Scanner scanner, DepositRepository repository, List<Deposit> deposits) {
        this.scanner = scanner;
        this.repository = repository;
        this.deposits = deposits;
    }

    public void start() {
        boolean needsExit = false;
        while (!needsExit) {
            printMenu();
            int choice = getValidIntChoice(1, 12);
            switch (choice) {
                case 1:  performCalculation(); break;
                case 2:  printProgramInfo(); break;
                case 3:  printDeveloperInfo(); break;
                case 4:  DemoRunner.demoAbstractClass(); break;
                case 5:  DemoRunner.demoComparable(); break;
                case 6:  DemoRunner.demoEnumAndRecord(); break;
                case 7:  demoCurrencySwitch(); break;
                case 8:  DemoRunner.demoExceptions(); break;
                case 9:  addDeposit(); break;
                case 10: showAllDeposits(); break;
                case 11: deleteDeposit(); break;
                case 12: System.out.println("Выход из программы..."); needsExit = true; break;
            }
        }
    }

    private void printMenu() {
        System.out.println("-----МЕНЮ-----");
        System.out.println("1. Выполнить расчёт");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Демонстрация абстрактного класса и наследников");
        System.out.println("5. Демонстрация Comparable (сортировка)");
        System.out.println("6. Демонстрация enum и record");
        System.out.println("7. Демонстрация switch с enum");
        System.out.println("8. Демонстрация исключений");
        System.out.println("9. Добавить вклад (сохраняется в JSON)");
        System.out.println("10. Показать все вклады");
        System.out.println("11. Удалить вклад");
        System.out.println("12. Выход");
    }

    public int getValidIntChoice(int min, int max) {
        while (true) {
            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                if (choice >= min && choice <= max) return choice;
                System.out.println("Ошибка! Введите число от " + min + " до " + max);
            } else {
                System.out.println("Ошибка! Введите целое число");
                scanner.next();
            }
        }
    }

    public double getValidDouble(String prompt, boolean strictlyPositive) {
        System.out.println(prompt);
        while (true) {
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                if (value <= 0 && strictlyPositive) {
                    System.out.println("Значение должно быть положительным!");
                } else if (!strictlyPositive && value < 0) {
                    System.out.println("Значение не должно быть отрицательным!");
                } else {
                    return value;
                }
            } else {
                System.out.println("Ошибка! Введите число");
                scanner.next();
            }
        }
    }

    public Currency getValidCurrency() {
        System.out.println("Выберите валюту: 1. RUB  2. USD  3. EUR");
        int c = getValidIntChoice(1, 3);
        return switch (c) {
            case 1 -> Currency.RUB;
            case 2 -> Currency.USD;
            case 3 -> Currency.EUR;
            default -> Currency.RUB;
        };
    }

    private void performCalculation() {
        double p = getValidDouble("Введите начальную сумму вклада", false);
        double r = getValidDouble("Введите годовой процент (в десятичном виде)", false);
        double n = getValidDouble("Введите количество начислений в год", true);
        double t = getValidDouble("Введите срок вклада в годах", true);
        double a = p * Math.pow((1 + r / n), (n * t));
        System.out.println("Ваши накопления через " + t + " лет будут равны " + a);
    }

    private void printProgramInfo() {
        System.out.println("-----Информация о программе-----");
        System.out.println("Вычисляет сложные проценты по формуле:");
        System.out.println("A = P * (1 + r / n) ^ (n * t), где");
        System.out.println("P - начальная сумма");
        System.out.println("r - годовая процентная ставка в виде десятичной дроби");
        System.out.println("n - количество начислений процентов в год");
        System.out.println("t - общий срок вклада в годах");
    }

    private void printDeveloperInfo() {
        System.out.println("-----Информация о разработчике-----");
        System.out.println("Выполнено ЕБ из 911!!");
    }

    private void demoCurrencySwitch() {
        Currency selected = getValidCurrency();
        double amount = getValidDouble("Введите сумму для конвертации в рубли:", false);
        System.out.println(amount + " " + selected.getCode() + " = "
                + String.format("%.2f", selected.toRubles(amount)) + " RUB");
    }

    private void addDeposit() {
        System.out.println("Тип вклада: 1. Простой  2. Сложный");
        int type = getValidIntChoice(1, 2);
        double principal = getValidDouble("Сумма вклада:", false);
        double rate = getValidDouble("Ставка (например 0.1):", false);
        double years = getValidDouble("Срок в годах:", true);
        Currency currency = getValidCurrency();

        Deposit deposit;
        if (type == 1) {
            deposit = new SimpleDeposit(principal, rate, years, currency);
        } else {
            int n = (int) getValidDouble("Количество начислений в год:", true);
            deposit = new CompoundDeposit(principal, rate, years, n, currency);
        }

        deposits.add(deposit);
        repository.save(deposits);
        System.out.println("Вклад добавлен: " + deposit);
    }

    private void showAllDeposits() {
        if (deposits.isEmpty()) {
            System.out.println("Список вкладов пуст.");
            return;
        }
        System.out.println("=== Все вклады ===");
        for (int i = 0; i < deposits.size(); i++) {
            Deposit d = deposits.get(i);
            String currencyLabel;
            // switch по enum в рабочем сценарии
            switch (d.getCurrency()) {
                case RUB: currencyLabel = "₽"; break;
                case USD: currencyLabel = "$"; break;
                case EUR: currencyLabel = "€"; break;
                default: currencyLabel = d.getCurrency().getCode();
            }
            System.out.println((i + 1) + ". " + d + " [" + currencyLabel + "]");
        }
    }

    private void deleteDeposit() {
        showAllDeposits();
        if (deposits.isEmpty()) return;
        System.out.println("Введите номер вклада для удаления:");
        int index = getValidIntChoice(1, deposits.size());
        Deposit removed = deposits.remove(index - 1);
        repository.save(deposits);
        System.out.println("Удалён: " + removed);
    }
}
