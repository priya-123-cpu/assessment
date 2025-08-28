
   import java.util.LinkedList;

    public class linkedlist {
        public static void main(String[] args) {
            // Create a LinkedList of strings
            LinkedList<String> names = new LinkedList<>();

            // Add 5 names to the LinkedList
            names.add("vishnu");
            names.add("priya");
            names.add("nani");
            names.add("pradeep");
            names.add("sudha");

            // Retrieve and print the 3rd element (index 2)
            String thirdName = names.get(2);
            System.out.println("The 3rd name in the list is: " + thirdName);
        }
    }



