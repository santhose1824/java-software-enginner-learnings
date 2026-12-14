package intermediateOperations;

import java.util.Arrays;
import java.util.List;

public class PeekOperation {
    public static void main(String[] args) {
        List<String> users = Arrays.asList(
                "alice", "bob", "charlie", "david", "emma",
                "frank", "grace", "henry", "isabella", "jack"
        );

        List<String> result = users.stream()
                .peek(n -> System.out.println("Original : " + n))
                .filter(n -> n.length() > 4)
                .peek(n -> System.out.println("Filtered : " + n))
                .map(String::toUpperCase)
                .peek(n -> System.out.println("Uppercase: " + n))
                .toList();

        System.out.println("Final: " + result);


    }

}
