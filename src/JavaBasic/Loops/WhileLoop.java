package JavaBasic.Loops;

public class WhileLoop {
    public static void main(String[] args) {

        int total = 0;
        int num = 1;

        while (total < 50) {
            total += num;
            num++;
        }

        System.out.println("Total: " + total);
    }
}
