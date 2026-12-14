package CollectionFrameWork.SetInterface;

import java.util.HashSet;
import java.util.Set;

public class SetExample1 {
    public static void main(String[] args) {
        Set<String> emails = new HashSet<>();

        emails.add("abc@gmail.com");
        emails.add("xyz@gmail.com");
        emails.add("abc@gmail.com");

        System.out.println(emails.size()); // 2
        // Because duplicate values are not stored as separate elements.
    }
}
//An application requires unique email registrations.
//You don't want the same email address registered multiple times.