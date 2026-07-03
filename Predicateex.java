package adv_java;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Predicateex {
    public static void main(String[] args) {
        Predicate<Integer> isEven = num -> num%2==0;
        System.out.println(isEven.test(10));
        System.out.println(isEven.test(7));

//        Consumer
        Consumer<String> print = name -> System.out.println("hello"+ name);
        print.accept("sam");

//        Supplier
        Supplier<Double> rand = () -> Math.random();
        System.out.println(rand.get());

        Function<String, Integer> getlen = str -> str.length();
        System.out.println(getlen.apply("samm"));

    }
}
//Predicate - it will return a boolean value while taking one input filed.
//useCase - list.stream().filter(x - x > 10); filter

//Consumer - it will take the input but return void
//usecase - list.foreach(x -> sout(x));

//supplier - it will just return a value
//usecase - generate UUID number

//function - it will take the value process it and return the output.
//usecase - list.stream().map(x -> x.lenght()) //map


//@FunctionalInterface
//interface abc{
//    void play();
//}
