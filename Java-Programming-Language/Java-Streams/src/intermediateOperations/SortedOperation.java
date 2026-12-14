package intermediateOperations;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortedOperation {
    public static void main(String[] args) {
        List<String> users = Arrays.asList(
                "henry", "alice", "jack", "emma", "bob",
                "isabella", "frank", "charlie", "grace", "david"
        );

        System.out.println("Original : " + users);

        System.out.println("A to Z   : " + users.stream()
                .sorted()
                .collect(Collectors.joining(", ")));

        System.out.println("Z to A   : " + users.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.joining(", ")));

        System.out.println("By length: " + users.stream()
                .sorted(Comparator.comparing(String::length))
                .collect(Collectors.joining(", ")));
    }
}
