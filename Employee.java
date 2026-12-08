
public class Employee {
    public static void main(String[] args) {
        int[] arr = {85, 92, 75, 92, 88, 85, 70};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num < first && num > second) {
                second = num;
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("Second highest distinct score does not exist");
        } else {
            System.out.println("Second Highest Score: " + second);
        }
    }
}
