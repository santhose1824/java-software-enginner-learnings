package inputConvertionToStreams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ArraysToStream {
    public static void main(String[] args) {
        int [] array = {10,48,54,23,24,76};

        // To convert the primitive array integer array to Stream
        final IntStream intStream = Arrays.stream(array);
        intStream.forEach(System.out::println);

        // To convert the Wrapper class array integer array to Stream
        Integer[] integerArray = {10,48,54,23,24,76};
        Stream<Integer> integerStream = Arrays.stream(integerArray);

        // To convert the Collections or List array integer array to Stream
        List<String> namesList = new ArrayList<>();
        namesList.add("John");
        namesList.add("Jane");
        namesList.add("Julie");
        namesList.add("Karl");
        namesList.add("Karen");

        Stream<String> names = namesList.stream();
        names.forEach(System.out::println);
    }
}
