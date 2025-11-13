package comfortsoft.test.task.service;

import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class FileHandlerService {

    public List<Integer> handleFile(Path path) {
        File file = path.toFile();
        if (!file.exists() || !file.isFile()) {
            throw new IllegalArgumentException("Файл не существует: " + path);
        }
        if (!file.getName().endsWith(".xlsx")) {
            throw new IllegalArgumentException("Файл должен быть в формате .xlsx");
        }

        String filePath = path.toFile().getAbsolutePath();
        List<Integer> numbers = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath); Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                Cell cell = row.getCell(0);
                if (cell == null) {
                    continue;
                }
                if (cell.getCellType() == CellType.NUMERIC) {
                    double value = cell.getNumericCellValue();
                    if (value == Math.floor(value)) {
                        numbers.add((int) value);
                    }
                }
            }
        } catch (IOException e) {
            log.error("Ошибка чтения .xlsx: {}", e.getMessage());
        }
        return numbers;
    }
}
