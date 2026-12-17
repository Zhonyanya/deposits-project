package deposits.app;

import deposits.service.DepositRepository;
import deposits.model.Deposit;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DepositRepository repository = new DepositRepository("deposits.json");
        List<Deposit> deposits = repository.load();

        ConsoleUI ui = new ConsoleUI(scanner, repository, deposits);
        ui.start();
    }
}