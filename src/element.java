
    import java.util.LinkedList;

    public class element {
        public static void main(String[] args) {
            // Create a LinkedList of strings
            LinkedList<String> colors = new LinkedList<>();

            // Add elements to the LinkedList
            colors.add("Red");
            colors.add("Green");
            colors.add("Blue");
            colors.add("Yellow");
            colors.add("Purple");

            // Display the original list
            System.out.println("Original LinkedList: " + colors);

            // Remove the first and last elements
            colors.removeFirst();  // Removes "Red"
            colors.removeLast();   // Removes "Purple"

            // Display the modified list
            System.out.println("After removing first and last elements: " + colors);
        }
    }









