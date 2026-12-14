package terminalOperations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class CountAndSumOperation {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

        long totalElements = list.stream().count();
        final int sum = list.stream().
                mapToInt(val -> val).sum();

        System.out.println(totalElements);
        System.out.println(sum);

    }
}
