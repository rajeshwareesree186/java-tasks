
public class Hospital {
    public static void main(String[] args) {
        int[] arr = {101, 105, 110, 115, 120, 125};
        int target = 115;

        int low = 0;
        int high = arr.length - 1;
        int found = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                found = mid;
                break;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (found != -1) {
            System.out.println("Patient ID exists");
            System.out.println("Index: " + found);
        } else {
            System.out.println("Patient ID does not exist");
        }
    }
}
