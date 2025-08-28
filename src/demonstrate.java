
    import java.util.ArrayList;

    public class demonstrate {
        public static void main(String[] args) {
            // Create an empty ArrayList of integers
            ArrayList<Integer> list = new ArrayList<>();

            // Check size and isEmpty on an empty list
            System.out.println("Initially:");
            System.out.println("Size of list: " + list.size());       // Output: 0
            System.out.println("Is list empty? " + list.isEmpty());   // Output: true

            // Add some elements
            list.add(10);
            list.add(20);

            // Check size and isEmpty after adding elements
            System.out.println("\nAfter adding elements:");
            System.out.println("Size of list: " + list.size());       // Output: 2
            System.out.println("Is list empty? " + list.isEmpty());   // Output: false
        }
    }




