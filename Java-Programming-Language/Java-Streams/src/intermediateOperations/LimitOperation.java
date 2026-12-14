package intermediateOperations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LimitOperation {
    public static void main(String[] args) {
        List<String> users = Arrays.asList(
                "alice", "bob", "charlie", "david", "emma",
                "frank", "grace", "henry", "isabella", "jack"
        );

        System.out.println("Original : " + users);

        System.out.println("limit(3) : " + users.stream()
                .limit(3)
                .collect(Collectors.joining(", ")));

        System.out.println("limit(5) : " + users.stream()
                .limit(5)
                .collect(Collectors.joining(", ")));

        System.out.println("limit(50): " + users.stream()
                .limit(50)
                .collect(Collectors.joining(", ")));
    }
}

