import java.util.*;

public class RemoveDuplicates {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== REMOVE DUPLICATE ELEMENTS =====");

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // LinkedHashSet removes duplicates
        // and maintains the original order
        LinkedHashSet<Integer> uniqueElements = new LinkedHashSet<>();

        for (int i = 0; i < n; i++) {
            uniqueElements.add(arr[i]);
        }

        System.out.println("\nOriginal Array:");
        System.out.println(Arrays.toString(arr));

        System.out.println("\nArray after removing duplicates:");
        System.out.println(uniqueElements);

        sc.close();
    }
}