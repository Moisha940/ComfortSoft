package comfortsoft.test.task.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.nio.file.Path;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderStatisticService {

    private final FileHandlerService fileHandlerService;

    public int getOrderStatistic(Path path, int k) {
        List<Integer> array = fileHandlerService.handleFile(path);

        return this.getOrderStatistic(array, k);
    }

    private int getOrderStatistic(List<Integer> array, int k) {
        if (k <= 0 || k > array.size()) {
            log.error("k порядковая статистика выходит за пределы");
            throw new IllegalArgumentException("k должен быть больше 0 и не меньше количества чисел");
        }

        --k;
        int left = 0;
        int right = array.size() - 1;

        while (true) {
            int mid = partition(array, left, right);
            if (mid == k) {
                return array.get(mid);
            } else if (k < mid) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
    }

    private int partition(List<Integer> array, int left, int right) {
        // можно было конечно брать пивот случайным образом
        int v = array.get((left + right) / 2);
        int i = left;
        int j = right;
        while (i <= j) {
            while (array.get(i) < v) {
                i++;
            }
            while (array.get(j) > v) {
                j--;
            }
            if (i >= j) {
                break;
            }
            swap(array, i++, j--);
        }
        return j;
    }

    private void swap(List<Integer> array, int i, int j) {
        int temp = array.get(i);
        array.set(i, array.get(j));
        array.set(j, temp);
    }
}
