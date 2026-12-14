package terminalOperations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ReduceOperations {
    public static void main(String[] args) {
        List<String> users = Arrays.asList(
                "alice", "bob", "charlie", "david", "emma",
                "frank", "grace", "henry", "isabella", "jack"
        );

        System.out.println(users);

       final Optional<String> result =  users.stream()
                       .reduce((a,b) -> a.length() >= b.length() ? a : b);

        System.out.println(result.get());
    }
}
