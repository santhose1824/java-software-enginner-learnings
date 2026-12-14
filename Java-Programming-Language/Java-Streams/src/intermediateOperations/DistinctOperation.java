package intermediateOperations;

import java.util.Arrays;
import java.util.List;

public class DistinctOperation {
    public static void main(String[] args) {
        List<String> users = Arrays.asList(
                "alice", "alice", "alice", "alice", "emma",
                "frank", "grace", "henry", "isabella", "jack"
        );


        users.stream()
                .distinct()
                .forEach(System.out::println);
    }
}
