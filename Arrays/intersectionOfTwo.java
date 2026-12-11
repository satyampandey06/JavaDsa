package Arrays;

public class intersectionOfTwo {
    public static void main(String[] args) {
        int [] arr1 = {10, 20, 30, 40};
        int [] arr2 = {20, 40, 50, 60};
        int n = arr1.length;
        int m = arr2.length;

        int[] iscn = new int[n + m];
        int index = 0;

        for (int i = 0; i < n; i++) {

            int found = 0;
            int duplicate = 0;

            for (int j = 0; j < m; j++) {
                if (arr1[i] == arr2[j]) {
                    found = 1;
                    break;
                }
            }

            if (found == 1) {
                for (int k = 0; k < index; k++) {
                    if (iscn[k] == arr1[i]) {
                        duplicate = 1;
                        break;
                    }
                }
            }

            if (found == 1 && duplicate == 0) {
                iscn[index] = arr1[i];
                index++;
            }
        }

        System.out.println("Intersection: ");

        for (int i = 0; i < index; i++) {
            System.out.print(iscn[i] + " ");
        }

    }
}
