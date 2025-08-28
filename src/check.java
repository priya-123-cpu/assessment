
    import java.util.ArrayList;

    public class check {
        public static void main(String[] args) {
            // Create an ArrayList of strings
            ArrayList<String> fruits = new ArrayList<>();

            // Add some elements to the list
            fruits.add("Apple");
            fruits.add("Banana");
            fruits.add("Orange");
            fruits.add("Grapes");

            // Element to search for
            String searchItem = "Orange";

            // Check if the element exists using contains()
            if (fruits.contains(searchItem)) {
                System.out.println(searchItem + " exists in the list.");
            } else {
                System.out.println(searchItem + " does not exist in the list.");
            }
        }
    }







