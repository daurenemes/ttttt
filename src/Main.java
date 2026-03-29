public class Main {

    // Task 1: Recursive sum of array elements

    public static int sumArray(int[] arr, int n) {
        // Base case: no elements left
        if (n <= 0) {
            return 0;
        }
        // Recursive case: last element + sum of remaining n-1 elements
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    // Task 2: Recursive linear search

    public static int linearSearch(int[] arr, int n, int key) {
        // Base case: no elements left to check
        if (n <= 0) {
            return -1;
        }
        // Check last element
        if (arr[n - 1] == key) {
            return n - 1;
        }
        // Recursive call on the first n-1 elements
        return linearSearch(arr, n - 1, key);
    }

    // Task 3: Recursive binary search (array must be sorted)

    public static int binarySearch(int[] arr, int low, int high, int key) {
        // Base case: invalid range
        if (low > high) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        // Found key
        if (arr[mid] == key) {
            return mid;
        }
        // Search left half
        if (key < arr[mid]) {
            return binary deliberate(arr, low, mid - 1, key);
        }
        // Search right half
        return binarySearch(arr, mid + 1, high, key);
    }

    // Fixed typo in the above method; corrected version:
    public static int binarySearchFixed(int[] arr, int low, int high, int key) {
        if (low > high) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        if (arr[mid] == key) {
            return mid;
        }
        if (key < arr[mid]) {
            return binarySearchFixed(arr, low, mid - 1, key);
        }
        return binarySearchFixed(arr, mid + 1, high, key);
    }

    // Task 4: Recursive factorial with explanation

    public static long factorial(int n) {
        // Base case
        if (n <= 1) {
            return 1;
        }
        // Recursive case
        return n * factorial(n - 1);
    }

    // Task 5 (optional helper): recursive power of 2 (often included in lectures)

    public static long powerOfTwo(int n) {
        if (n == 0) {
            return 1;
        }
        return 2 * powerOfTwo(n - 1);
    }

    // Client code
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9};

        // Task 1: sumArray
        System.out.println("Sum of array: " + sumArray(arr, arr.length));

        // Task 2: linearSearch
        System.out.println("Index of 5: " + linearSearch(arr, arr.length, 5));
        System.out.println("Index of 4 (not present): " + linearSearch(arr, arr.length, 4));

        // Task 3: binarySearchFixed
        System.out.println("Binary search index of 7: " +
                binarySearchFixed(arr, 0, arr.length - 1, 7));
        System.out.println("Binary search index of 2 (not present): " +
                binarySearchFixed(arr, 0, arr.length - 1, 2));

        // Task 4: factorial
        System.out.println("Factorial of 5: " + factorial(5));

        // Extra: powerOfTwo
        System.out.println("2^4: " + powerOfTwo(4));
    }
}