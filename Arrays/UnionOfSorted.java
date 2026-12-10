package Arrays;

public class UnionOfSorted {
    public static void main(String[] args) {
        int[] arr1 = { 1, 2, 3, 4 };
        int[] arr2 = { 2, 3, 5, 6 };
        int n = arr1.length;
        int m = arr2.length;

        int[] union = new int[n + m];
        int index = 0;

        // Traverse first array
        for (int i = 0; i < n; i++) {
            boolean found = false;

            for (int j = 0; j < index; j++) {
                if (union[j] == arr1[i]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                union[index] = arr1[i];
                index++;
            }
        }
        // Traverse second array
        for (int i = 0; i < m; i++) {
            boolean found = false;

            for (int j = 0; j < index; j++) {
                if (union[j] == arr2[i]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                union[index] = arr2[i];
                index++;
            }
        }
        // Print union
        System.out.print("Union of Arrays: ");

        for (int i = 0; i < index; i++) {
            System.out.print(union[i] + " ");
        }
    }
}
