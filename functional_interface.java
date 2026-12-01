package Modern_Java;
import java.time.LocalDateTime;
import java.util.function.*;
public class functional_interface {

    public static void main(String[] args) {

        Predicate<Integer> isEven = num -> num % 2 == 0;
        System.out.println(isEven.test(10)); 

        Supplier<String> time = () -> "Current Time: " + LocalDateTime.now();
        System.out.println(time.get());

        Consumer<String> upper = text -> System.out.println(text.toUpperCase());
        upper.accept("hello java"); 

        Function<String, Integer> Length = str -> str.length();
        System.out.println(Length.apply("Functional"));

        BiPredicate<String, Integer> isLengthEqual = (str, len) -> str.length() == len;
        System.out.println(isLengthEqual.test("Java", 4)); 
        
        BiConsumer<String, Integer> print = (name, age) -> System.out.println(name + " is " + age + " years old.");
        print.accept("Rohan", 25);

        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println(add.apply(15, 25)); 

        UnaryOperator<Integer> square = n -> n * n;
        System.out.println("Square of 6: " + square.apply(6)); 

        BinaryOperator<Integer> multiply = (a, b) -> a * b;
        System.out.println("Product: " + multiply.apply(4, 5)); 
    }
}

