package terminalOperations;

import java.util.Arrays;
import java.util.List;

public class AnyMatchOperation {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

        boolean hasEven = list.stream()
                .anyMatch(val -> val % 2 == 0);

        System.out.println(hasEven);
    }
}
