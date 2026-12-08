
import java.util.*;

public class Ecommerce {
    public static void main(String[] args) {
        int[] arr = {101, 102, 103, 101, 104, 102, 105};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : arr) {
            if (seen.contains(num)) {
                duplicates.add(num);
            } else {
                seen.add(num);
            }
        }

        if (duplicates.isEmpty()) {
            System.out.println("No duplicates found");
        } else {
            System.out.println("Duplicate order IDs: " + duplicates);
        }
    }
}
