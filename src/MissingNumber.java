public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 6};

        int n = arr.length + 1; // since one number is missing

        // Expected sum of numbers from 1 to n
        int expectedSum = n * (n + 1) / 2;

        // Actual sum of given array
        int actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }

        int missingNumber = expectedSum - actualSum;

        System.out.println("Missing number: " + missingNumber);
    }
}
