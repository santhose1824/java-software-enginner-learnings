package terminalOperations;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MinAndMaxOperation {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);

        int min = list.stream().min(Comparator.naturalOrder()).get();
        int max = list.stream().max(Comparator.naturalOrder()).get();


        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
    }
}
