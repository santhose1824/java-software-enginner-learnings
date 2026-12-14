package intermediateOperations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FilterOperation {
    public static void main(String[] args) {
        List<String> users = Arrays.asList(
                "alice", "bob", "charlie", "david", "emma",
                "frank", "grace", "henry", "isabella", "jack"
        );

        System.out.println(users);

        System.out.println("===================================================");
        users.stream()
                .filter(user -> user.length() > 4)
                .forEach(System.out::println);
        System.out.println("===================================================");

        System.out.println("===================================================");
        users.stream()
                .filter(user -> user.charAt(1) == 'a')
                .forEach(System.out::println);
        System.out.println("===================================================");
    }
}
