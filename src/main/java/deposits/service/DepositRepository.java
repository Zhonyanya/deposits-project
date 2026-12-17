package deposits.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import deposits.model.Deposit;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// П.2 — сущность для сохранения: список вкладов List<Deposit>
public class DepositRepository {
    private final ObjectMapper mapper;
    private final String filePath;

    public DepositRepository(String filePath) {
        this.filePath = filePath;
        this.mapper = new ObjectMapper();
        // Красивый вывод JSON с отступами
        this.mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    // П.3 — чтение при запуске
    public List<Deposit> load() {
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("Файл " + filePath + " не найден. Создаётся новый список.");
            return new ArrayList<>();
        }
        try {
            List<Deposit> deposits = mapper.readValue(file, new TypeReference<List<Deposit>>() {});
            System.out.println("Загружено вкладов из файла: " + deposits.size());
            return deposits;
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // П.3 — запись после изменения данных
    public void save(List<Deposit> deposits) {
        try {
            mapper.writeValue(new File(filePath), deposits);
            System.out.println("Сохранено вкладов в файл: " + deposits.size());
        } catch (IOException e) {
            System.out.println("Ошибка записи файла: " + e.getMessage());
        }
    }
}