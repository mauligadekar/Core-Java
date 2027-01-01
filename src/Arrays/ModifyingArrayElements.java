package Arrays;

public class ModifyingArrayElements {
    public static void main(String[] args) {

        int[] scores = {90, 80, 70, 60};

        scores[2] = 75; // Change the third element from 70 to 75

        for(int i = 0; i < scores.length; i++) {
            System.out.println("Score " + i + ": " + scores[i]);
        }
    }
}
