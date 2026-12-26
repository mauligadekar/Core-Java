package Java8Features.FunctionalInterface3;

import Java8Features.LambdaExpression2.Test2;
import Java8Features.LambdaExpression2.Test3;
import Java8Features.LambdaExpression2.Test4;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class FunctionalInterfaceExample {
    public static void main(String[] args) {

        // We have used predifined interfaces
        // Function Interface
        Function<Integer, Integer> r = (t) -> { // it can work with the premitive also ex. PredicateInt Interface is there

            int c = 20;
            double d = 10.5;
            System.out.println(t);
            return c; // if we do not provide return we will get error, how our compiler will know which statemet will print
            //  like  int , double

        };

        System.out.println(r.apply(10));

        // Consumer Interface used here
        Consumer<String> t3 = (f) ->{

            System.out.println(f);
        };

        t3.accept("Mauli");

        // Used Supplier Interface here Instead of creating seprate interface
        Supplier<String> t4 = () ->{

            return "Lambda Expression";
        };
        System.out.println(t4.get());
    }
}
