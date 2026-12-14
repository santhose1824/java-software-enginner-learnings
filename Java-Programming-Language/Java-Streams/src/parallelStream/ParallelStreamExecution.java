package parallelStream;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.stream.LongStream;

public class ParallelStreamExecution {
    public static void main(String[] args) {
        long [] array = new long[20000];

        for(int i = 0; i < array.length; i++){
            array[i] = i+1;
        }

        long start = System.currentTimeMillis();
        long sequentialSum = Arrays.stream(array)
                .map(ParallelStreamExecution::factorial)
                .sum();
        long end = System.currentTimeMillis();
        System.out.println("Sequential sum of factorials : " + sequentialSum);
        System.out.println("Time Taken : " + (end - start)+" ms");


        start = System.currentTimeMillis();
        long parallelSum = Arrays.stream(array)
                .parallel()
                .map(ParallelStreamExecution::factorial)
                .sum();
        end = System.currentTimeMillis();

        System.out.println("Parallel Sum of factorials : " + parallelSum);
        System.out.println("Time Taken : " + (end - start)+" ms");


    }

    public static long factorial(long num){
        return LongStream.rangeClosed(1,num)
                .reduce(1, (a,b)->a*b);
    }
}
