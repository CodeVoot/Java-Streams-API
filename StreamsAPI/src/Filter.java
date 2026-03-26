import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Filter {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(0,1,2,3,4);

        // it is used to filter out the elements based on a condition.
        list.stream().filter(x -> x%2==0).filter(y-> y!=0).forEach(System.out::println);
        System.out.println();

        // map() is used to transform each element of the stream
        list.stream().map(x-> x*x).forEach(System.out::println);
        System.out.println();

        // reduce() combines all elements of a stream into a single result.
        int sum = list.stream().reduce(0,(a,b)-> a+b);
        System.out.println(sum);
        System.out.println();

        // to print stream elements individually rather to print into the stream as a list
        List<Integer> number = list.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
        System.out.println(number);
        System.out.println();

        // sorted() sorts elements in natural order.
        // distinct() to remove the duplicate elements from the stream

        List<Integer> li = Arrays.asList(4,5,7,7,1,10,50,2);

        li.stream().sorted().forEach(System.out::println);
        System.out.println();

        li.stream().distinct().forEach(System.out::println);

        // limit(integer) to print the given number of elements based on the parameter




    }
}
