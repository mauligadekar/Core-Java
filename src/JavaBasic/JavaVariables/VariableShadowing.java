package JavaBasic.JavaVariables;

public class VariableShadowing {
    int value = 10; // instance variable

    void display() {
        int value = 20; // local variable shadows instance variable
        System.out.println("Local Value: " + value);        // 20

        // Use this.variableName to access the instance variable.
        System.out.println("Instance Value: " + this.value); // 10
    }

    public static void main(String[] args) {

    }
}
