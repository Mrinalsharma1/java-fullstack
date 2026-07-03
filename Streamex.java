package adv_java;

import java.util.Arrays;
import java.util.List;

public class Streamex {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,4,6,8,5);

//        list.stream().forEach(x -> System.out.print(x));

        //get even number through java8
        List<Integer> list1 = Arrays.asList(1,2,3,4,5,6);
        list1.stream()
                .filter(x -> x%2==0)
                .map(x -> x*x)
                //.forEach(x -> System.out.print(x));
                .forEach(System.out::println); //:: method refrences

//        list1.stream().map(x -> x*x).forEach(System.out::println);

        //print unique num from list1
        list1.stream().distinct().forEach(System.out::println);

        //count the number through stream
        long count = list1.stream().filter(x -> x > 2).count();
        System.out.println(count);


        // source -> intermediate -> terminal
//        list.stream().filter().map().collect()
    }
}
