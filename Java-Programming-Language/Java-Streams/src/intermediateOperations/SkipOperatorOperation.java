package intermediateOperations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SkipOperatorOperation {
    public static void main(String[] args) {
        List<String> users = Arrays.asList(
                "alice", "bob", "charlie", "david", "emma",
                "frank", "grace", "henry", "isabella", "jack"
        );

        System.out.println("Original : " + users);


        System.out.println("skip(3)  : " + users.stream()
                .skip(3)
                .collect(Collectors.joining(", ")));

        System.out.println("skip(7)  : " + users.stream()
                .skip(7)
                .collect(Collectors.joining(", ")));

        System.out.println("skip(20) : " + users.stream()
                .skip(20)
                .toList());
    }
}
