package JavaBasic.Loops;

public class Continue {
    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                continue; // skip this iteration
            }
            System.out.println(i);
        }
    }
}
