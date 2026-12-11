import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
public class Example {

    public static void main(String[] args) {
    List<Integer> numbers = List.of(12,34,23,1,2,3,67,90,67,76,89,90);
    List<String> names = new ArrayList<>(List.of("Akanksha", "Kumari"));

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

    //

    }
    
}
