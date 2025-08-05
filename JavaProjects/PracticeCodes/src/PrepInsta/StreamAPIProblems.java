package PrepInsta;

import java.util.*;
import java.util.stream.Collectors;

public class StreamAPIProblems {
    public static void main(String[] args) {

        /*
         ✅ Question 1: Filter even numbers from the list
         ✅ Input: [1, 2, 3, 4, 5, 6, 7, 8]
         ✅ Output: [2, 4, 6, 8]
        */
        List<Integer> numbersList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        System.out.println("✅ Even numbers in the list:");
        numbersList.stream()
                .filter(num -> num % 2 == 0)
                .forEach(num -> System.out.print(num + " "));
        System.out.println();

        /*
         ✅ Question 2: Convert list of strings to uppercase using lambda
         ✅ Input: ["java", "spring", "stream"]
         ✅ Output: ["JAVA", "SPRING", "STREAM"]
        */
        List<String> wordList = Arrays.asList("java", "spring", "stream");
        System.out.println("\n✅ Using lambda expressions to convert to uppercase:");
        wordList.stream()
                .map(word -> word.toUpperCase())
                .forEach(System.out::println);

        /*
         ✅ Question 2 (continued): Convert list of strings to uppercase using method reference
         ✅ Input: ["java", "spring", "stream"]
         ✅ Output: ["JAVA", "SPRING", "STREAM"]
        */
        System.out.println("\n✅ Using method reference to convert to uppercase:");
        wordList.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        /*
         ✅ Question 3: Count names starting with 'A'
         ✅ Input: ["Alice", "Bob", "Angela", "David", "Alex"]
         ✅ Output: 3
        */
        List<String> nameList = Arrays.asList("Alice", "Bob", "Angela", "David", "Alex");
        List<String> namesStartingWithA = nameList.stream()
                .filter(name -> name.startsWith("A"))
                .toList();
        long countNamesWithA = namesStartingWithA.size();
        System.out.println("\n✅ Names starting with 'A': " + namesStartingWithA);
        System.out.println("Total names starting with 'A': " + countNamesWithA);

        /*
         ✅ Question 4: Remove duplicate numbers from list
         ✅ Input: [1, 2, 2, 3, 4, 4, 5]
         ✅ Output: [1, 2, 3, 4, 5]
        */
        List<Integer> numbersWithDuplicates = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        System.out.println("\n✅ Distinct numbers from the list:");
        numbersWithDuplicates.stream()
                .distinct()
                .forEach(num -> System.out.print(num + " "));
        System.out.println();

        /*
         ✅ Question 5: Find first number greater than 10 (showing all greater than 13 here)
         ✅ Input: [5, 8, 13, 2, 15]
         ✅ Output: 15
        */
        List<Integer> mixedNumbers = Arrays.asList(5, 8, 13, 2, 15);
        System.out.println("\n✅ Numbers greater than 13:");
        mixedNumbers.stream()
                .filter(num -> num > 13)
                .forEach(System.out::println);

        /*
         ✅ Question 7: Find sum of elements using reduce
         ✅ Input: [10, 20, 30, 40]
         ✅ Output: 100
        */
        List<Integer> numberList = Arrays.asList(10, 20, 30, 40);

        // ✅ Using lambda expression to sum elements
        Optional<Integer> sumWithLambda = numberList.stream()
                .reduce((a, b) -> a + b);
        System.out.println("Sum using lambda: " + sumWithLambda.orElse(null));

        // ✅ Using method reference to sum elements
        Optional<Integer> sumWithMethodRef = numberList.stream()
                .reduce(Integer::sum);
        System.out.println("Sum using method reference: " + sumWithMethodRef.orElse(null));

        /*
         ✅ Question 8: Find longest word in list
         ✅ Input: ["cat", "elephant", "tiger", "lion"]
         ✅ Output: "elephant"
        */
        List<String> animals = Arrays.asList("cat", "elephant", "tiger", "lion");
        String longestWord = animals.stream()
                .max((w1, w2) -> Integer.compare(w1.length(), w2.length()))
                .orElse(null);
        System.out.println("Longest word: " + longestWord);

        /*
         ✅ Question 9: Map list of strings to their lengths
         ✅ Input: ["Java", "Spring", "API"]
         ✅ Output: [4, 6, 3]
        */
        List<String> wordList2 = Arrays.asList("Java", "Spring", "API");
        List<Integer> wordLengths = wordList2.stream()
                .map(word -> word.length())
                .toList();
        System.out.println("Lengths of words: " + wordLengths);

        /*
         ✅ Question 10: Group names by length
         ✅ Input: ["hi", "java", "hello", "go", "code"]
         ✅ Output: {2=[hi, go], 4=[java, code], 5=[hello]}
        */
        List<String> nameList2 = Arrays.asList("hi", "java", "hello", "go", "code");
        Map<Integer, List<String>> namesGroupedByLength = nameList2.stream()
                .collect(Collectors.groupingBy(name -> name.length()));
        System.out.println("Names grouped by length: " + namesGroupedByLength);
    }
}
