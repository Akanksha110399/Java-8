import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
public class Example {

    public static void main(String[] args) {
    List<Integer> numbers = List.of(12,34,23,1,2,3,67,90,67,76,89,90);
    List<String> names = List.of("Akanksha", "Kumari", "Akanksha", "Java", "Java");

    //sum
    Integer sums = numbers.stream().mapToInt(Integer::intValue).sum();
    System.out.println(sums);

    //multiply
    // long prod = numbers.stream()
    //     .mapToLong(Integer::longValue)
    //     .reduce(1L, (a, b) -> a * b);

    long prod = numbers.stream().mapToLong(Integer::longValue).reduce(1L, (a,b)->a*b);
    System.out.println(prod);

    //sorting

    List<Integer> asc = numbers.stream().sorted().toList();
    System.out.println(asc);

    List<Integer> desc = numbers.stream().sorted(Comparator.reverseOrder()).toList();
    System.out.println(desc);

    //distinct
    List<Integer> dist = numbers.stream().distinct().toList();
    System.out.println(dist);

    //even-odd
    Map<Boolean,List<Integer>> sorted = numbers.stream().collect(Collectors.partitioningBy(n->n%2==0));
    // Map<Boolean,List<Integer>> sorted = numbers.stream().collect(Collectors.groupingBy(n->n%2==0));
    List<Integer> even = sorted.get(true);
    System.out.println(even);
    List<Integer> odd = sorted.get(false);
    System.out.println(odd);

    //even-square
    List<Integer> sqr = numbers.stream().filter(n->n%2==0).map(n->n*n).collect(Collectors.toList());
    System.out.println(sqr);

    //uppercase
    List<String> upper = names.stream().map(String::toUpperCase).collect(Collectors.toList());
    System.out.println(upper);

    //lowercase
    List<String> lower = names.stream().map(String::toLowerCase).collect(Collectors.toList());
    System.out.println(lower);

    //length wise
    List<String> len = names.stream().sorted(Comparator.comparingInt(String::length)).collect(Collectors.toList());
    System.out.println(len);

    List<String> len1 = names.stream().sorted(Comparator.comparingInt(String::length).reversed()).collect(Collectors.toList());
    System.out.println(len1);

    //count occurences
    Map<String,Long> cnt = names.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
    System.out.println(cnt);

    String str = "This is a whole sentence with java kafka java kafka java";
    String[] values = str.split("\\ ");
    List<String> vals = Arrays.asList(values);
    System.out.println(vals);
    
    //count clubbing same words
    Map<String,Long> result = vals.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
    System.out.println(result);

    //first non-repeating character
    Map<Character,Long> counted = str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,Collectors.counting()));
    Character c = counted.entrySet().stream().filter(n->n.getValue()==1).map(Map.Entry::getKey).findFirst().orElse(null);
    System.out.println(c);





    }
    
}
