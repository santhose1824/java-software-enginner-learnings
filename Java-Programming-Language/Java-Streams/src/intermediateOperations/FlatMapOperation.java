package intermediateOperations;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class FlatMapOperation {
    public static void main(String[] args) {
        List<List<String>>users = Arrays.asList(
                Arrays.asList("alice", "bob"),
                Arrays.asList("charlie", "david"),
                Arrays.asList("emma","frank"),
                Arrays.asList("grace", "henry"),
                Arrays.asList("isabella", "jack")
        );


        System.out.println(users);


        users.stream()
                .flatMap(Collection::stream)
                .map(String::toUpperCase)
                .forEach(System.out::println);

    }
}
