
import java.util.*;

public class Bank{
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int target = 70;

        HashMap<Integer, Integer> map = new HashMap<>();

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            if (map.containsKey(complement)) {
                System.out.println("Matching transactions: "
                        + complement + " and " + arr[i]);

                System.out.println("Indices: "
                        + map.get(complement) + " and " + i);

                found = true;
                break;
            }

            map.put(arr[i], i);
        }

        if (!found) {
            System.out.println("No matching transactions");
        }
    }
}
