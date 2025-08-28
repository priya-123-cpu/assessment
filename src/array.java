
    import java.util.ArrayList;

    public class array {
        public static void main(String[] args) {
            // Create an ArrayList of integers
            ArrayList<Integer> numbers = new ArrayList<>();

            // Add 10 numbers to the ArrayList
            for (int i = 1; i <= 10; i++) {
                numbers.add(i);  // You can change the values as needed
            }

            // Print the numbers using a for-each loop
            System.out.println("Numbers in the ArrayList:");
            for (int num : numbers) {
                System.out.println(num);
            }
        }
    }
