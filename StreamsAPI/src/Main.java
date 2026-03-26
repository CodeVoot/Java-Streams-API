import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

        // we often use this empty() to avoid any null value for streams
        Stream<String> streamEmpty = Stream.empty();

        // Stream of an array
        List<String> li = Arrays.asList("a","b","c");
        Stream<String> st = li.stream();

        // Stream builder
        Stream<String> streamBuilder =  Stream.<String>builder().add("a").add("b").add("c").build();

    }
}