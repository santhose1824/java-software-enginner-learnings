package terminalOperations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CollectOperation {
    public static void main(String[] args) {
        List<String> users = Arrays.asList(
                "alice", "bob", "charlie", "david", "emma",
                "frank", "grace", "henry", "isabella", "jack"
        );

        users.stream()
                .distinct()
                .collect(Collectors.toSet())
                .forEach(System.out::println);
    }
}
