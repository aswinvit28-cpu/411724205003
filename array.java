public class array {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 5, 6, 7};

        int i = 0;
        while (i < arr1.length) {
            System.out.print(arr1[i] + " ");
            i++;
        }

        i = 0;
        while (i < arr2.length) {
            if (arr2[i] != 3 && arr2[i] != 4 && arr2[i] != 5) {
                System.out.print(arr2[i] + " ");
            }
            i++;
        }
    }
}