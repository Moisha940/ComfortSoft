package comfortsoft.test.task.api;

import comfortsoft.test.task.service.OrderStatisticService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Path;

@RestController
@RequiredArgsConstructor
@Tag(name = "Order Statistic", description = "Поиск N-го минимального элемента в Excel-файле")
public class OrderStatisticController {
    private final OrderStatisticService orderStatisticService;

    @GetMapping("/order-statistic")
    @Operation(summary = "Найти N-ное минимальное число",
            description = "Принимает путь к .xlsx файлу и число N. Возвращает N-ное по возрастанию число.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успешно"),
            @ApiResponse(responseCode = "400", description = "Некорректный путь или N")
    })
    public int findOrderStatistic(
            @Parameter(description = "Путь к .xlsx файлу") @RequestParam("path") Path path,
            @Parameter(description = "Порядковый номер (1 = минимальное)") @RequestParam("N") int n) {
        return orderStatisticService.getOrderStatistic(path, n);
    }
}
