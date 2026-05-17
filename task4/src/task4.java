import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public class task4 {
    private static int solution(int[] numbers) {
        Arrays.sort(numbers);

        int median = numbers[numbers.length / 2];
        int diff = 0;

        for (int num : numbers) {
            diff += Math.abs(num - median);
        }

        return diff <= 20 ? diff : -1;
    }

    public static void main(String[] args) throws IOException {
        Path numsPath = Paths.get(args[0]);
        int[] numbers = Files
                .readAllLines(numsPath)
                .stream()
                .mapToInt(Integer::parseInt)
                .toArray();

        int result = solution(numbers);

        System.out.print((result != -1) ? result :
                "20 ходов недостаточно для приведения всех элементов массива к одному числу");
    }
}
