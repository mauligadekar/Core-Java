package Java8Features.LambdaExpression2;

public class LambdaExpressionExample {
    public static void main(String[] args) {

        String x = "Mauli";

       // wrte a lambda for Test2 interface abstract method
        Test2  r = (t) -> {

            int c = 20;
            double d = 10.5;
            System.out.println(t);
            return c; // if we do not provide return we will get error, how our compiler will know which statemet will print
                      //  like  int , double

        };

        System.out.println(r.show(10));

        // wrte a lambda for Test3 interface abstract method
        Test3 t3 = (f) ->{

            System.out.println(f);
        };

        t3.display("Mauli");


        // Write a lambda for Test4 Interface abstract method
        // No need to pass anything because abstract method is not taking parameter in Test4 class
        Test4 t4 = () ->{

            return "Lambda Expression";
        };
        System.out.println(t4.show());

        // Lambda is applicable only when we have only we have one abstract method
        // for more that one abstract method Lambda is not applicable
        // so thats why function interface comes.
    }
}
