package PrepInsta;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamAPIs {
    public static void main(String[] args) {

        List<Integer> evenCheckList = Arrays.asList(1, 2, 3, 4);

        // 1. allMatch
        // Checks if all elements in the stream match the condition (even numbers)
        boolean allEven = evenCheckList.stream().allMatch(n -> n % 2 == 0);
        System.out.println("Are all numbers in evenCheckList even? " + allEven);

        // 2. anyMatch
        // Checks if any element in the stream matches the condition (even number)
        boolean anyEven = evenCheckList.stream().anyMatch(n -> n % 2 == 0);
        System.out.println("Is there any even number in evenCheckList? " + anyEven);

        // 3. builder + forEach
        // Builds a stream using Stream.builder() and prints each element using forEach
        Stream<String> fruitStream = Stream.<String>builder()
                .add("Apple")
                .add("Banana")
                .add("Mango")
                .build();
        System.out.println("Fruits from the stream:");
        fruitStream.forEach(System.out::println);


        List<Integer> toListData = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

        // 4. toList (Java 16+)
        // Collects the stream elements into a List
        // List<Integer> collectedListOld = toListData.stream().collect(Collectors.toList()); // Java 8+
        List<Integer> collectedListNew = toListData.stream().toList(); // New way to collect into a List (Java 16+)
        System.out.println("Collected toListData using stream.toList(): " + collectedListNew);

        List<Integer> collectStringList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

        // 5. collect (with StringBuilder)
        // Using collect with three parameters:
        // 1. Supplier: StringBuilder::new - creates a new StringBuilder
        // 2. Accumulator: StringBuilder::append - appends each element to the StringBuilder
        // 3. Combiner: StringBuilder::append - merges two StringBuilders (used in parallel streams)
        // (sb, n) -> sb.append(n) is a lambda form and can be replaced with method reference StringBuilder::append
        StringBuilder stringBuilder = collectStringList.stream().collect(
                StringBuilder::new,
                StringBuilder::append,
                StringBuilder::append
        );
        System.out.println("Concatenated numbers from collectStringList as string: " + stringBuilder);

        // 6. concat
        // Combines two streams into one
        Stream<Integer> stream1 = Stream.of(1, 2);
        Stream<Integer> stream2 = Stream.of(3, 4);
        Stream<Integer> mergedStream = Stream.concat(stream1, stream2);
        System.out.println("Concatenated values from stream1 and stream2:");
        mergedStream.forEach(System.out::println);

        List<Integer> duplicateList = Arrays.asList(1, 2, 3, 4, 2, 5, 6, 1, 2, 4, 2);

        // 7. count
        // Counting number of elements in evenCheckList
        System.out.println("Count of elements in evenCheckList: " + evenCheckList.stream().count());

        // 8. distinct
        // Distinct values from duplicateList
        System.out.println("Distinct elements from duplicateList:");
        duplicateList.stream().distinct().forEach(System.out::println);

        // 9. empty
        // Creates an empty stream
        Stream<Integer> emptyStream = Stream.empty();
        System.out.println("Count of elements in emptyStream: " + emptyStream.count());

        List<Integer> filteringList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

        // 10. filter
        // Filter even numbers and print
        System.out.println("Even numbers from filteringList:");
        filteringList.stream().filter(n -> n % 2 == 0).forEach(System.out::println);

        // 11. findAny
        // Find any element from filteringList
        Optional<Integer> any = filteringList.stream().findAny();
        System.out.println("Any element from filteringList: " + any.orElse(-1));

        // 12. findFirst
        // Find first element from filteringList
        Optional<Integer> first = filteringList.stream().findFirst();
        System.out.println("First element from filteringList: " + first.orElse(-1));

        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(5, 6, 7)
        );

        // 13. flatMap
        // Flatten nested lists using flatMap
        // In this line instead of .flatMap(list -> list.stream()) we are using this .flatMap(List::stream)
        System.out.println("Flattened elements using flatMap from nestedList:");
        nestedList.stream().flatMap(List::stream).forEach(System.out::println);

        // 14. forEach (on nested list)
        // Print each sublist directly
        System.out.println("Original sublists in nestedList:");
        nestedList.stream().forEach(System.out::println);

        List<Integer> orderedList = Arrays.asList(4, 7, 2, 5, 8, 1, 6);

        // 15. forEachOrdered
        // Processes elements in the encounter order (used with parallel streams for order)
        System.out.println("Elements printed using forEachOrdered:");
        orderedList.stream().forEachOrdered(System.out::println);

        // 16. limit
        // Limits the number of elements in the stream
        System.out.println("First 3 elements from orderedList using limit:");
        orderedList.stream().limit(3).forEach(System.out::println);

        // 17. generate
        // Generates an infinite stream using a Supplier, limited to 3 values
        System.out.println("Stream generated using Stream.generate():");
        Stream.generate(() -> "Hello")
                .limit(3)
                .forEach(System.out::println);

        // 18. iterate
        // Generates a stream with a seed and iterative function
        System.out.println("Stream generated using Stream.iterate():");
        Stream.iterate(1, n -> n + 2)
                .limit(5)
                .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // 19. map
        // Using the Lambda Function
        // Transforms each element in the stream (e.g., doubles each number)
        List<Integer> mapInputList = Arrays.asList(1, 2, 3, 4);
        mapInputList.stream().map(n -> n * 2).forEach(n -> System.out.print(n + " "));
        System.out.println();

        List<Integer> statsList = Arrays.asList(2, 66, 3, 43, 24, 66, 35, 67, 34, 87);

        // 20. max
        // Using the Lambda Function
        // Optional<Integer> max = statsList.stream().max((a, b) -> a.compareTo(b));
        // Using the Method Reference
        // Returns the maximum element in the stream using Comparator
        Optional<Integer> max = statsList.stream().max(Integer::compareTo);
        System.out.println("Maximum element in statsList: " + max.orElse(null));

        // 21. min
        // Using the Lambda Function
        // Optional<Integer> min = statsList.stream().min((a, b) -> a.compareTo(b));
        // Using the Method Reference
        // Returns the minimum element in the stream using Comparator
        Optional<Integer> min = statsList.stream().min(Integer::compareTo);
        System.out.println("Minimum element in statsList: " + min.orElse(null));

        // 22. noneMatch
        // Checks if no elements match the given predicate
        boolean noneEven = statsList.stream()
                .noneMatch(n -> n % 2 == 0);
        System.out.println("Are no elements in statsList even? " + noneEven);

        // 23. of (varargs)
        Stream<Integer> streamOfMultiple = Stream.of(1, 2, 3);
        streamOfMultiple.forEach(System.out::println);

        // 24. of (single element)
        Stream<Integer> streamOfSingle = Stream.of(1);
        streamOfSingle.forEach(System.out::println);

        // 25. peek
        // Allows debugging by peeking each element as it flows through the stream
        List<Integer> debugList = Arrays.asList(1, 2, 3);
        debugList.stream()
                .peek(n -> System.out.println("Processing: " + n))
                .forEach(System.out::println);

        List<Integer> reduceList = Arrays.asList(1, 2, 3, 4, 5, 6);

        // 26. reduce
        // Reduces the stream into a single sum value
        Optional<Integer> sum = reduceList.stream().reduce((a, b) -> a + b);
        System.out.println("Sum using reduce: " + sum.orElse(null));

        // 27. skip
        // Skips the first 3 elements
        System.out.println("Elements after skipping first 3:");
        reduceList.stream().skip(3).forEach(System.out::println);

        // 28. sorted (ascending)
        System.out.println("Sorted in ascending order:");
        reduceList.stream().sorted().forEach(System.out::println);

        // 29. sorted (descending)
        System.out.println("Sorted in descending order:");
        reduceList.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
    }
}