
import java.util.ArrayList;

public class m5q5 {
    public static void main(String[] args) {

        // Create an ArrayList
        ArrayList<String> list = new ArrayList<>();

        // Add elements
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        list.add("Orange");

        System.out.println("Original ArrayList: " + list);

        // Remove an element
        list.remove("Banana");

        System.out.println("After Removing: " + list);

        // Iterate using for-each loop
        System.out.println("ArrayList Elements:");

        for (String fruit : list) {
            System.out.println(fruit);
        }
    }
}
