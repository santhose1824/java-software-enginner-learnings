package intermediateOperations;

import java.util.Arrays;
import java.util.List;

public class MapOperation {
    public static void main(String[] args) {
        List<String> users = Arrays.asList(
                "alice", "bob", "charlie", "david", "emma",
                "frank", "grace", "henry", "isabella", "jack"
        );

        System.out.println(users);

        System.out.println("===================================================");
        users.stream()
                .map(user -> user.replace('a', 'z'))
                .forEach(System.out::println);
        System.out.println("===================================================");
    }
}
