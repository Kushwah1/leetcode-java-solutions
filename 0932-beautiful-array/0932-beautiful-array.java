class Solution {
    public int[] beautifulArray(int n) {

        int[] arr = new int[n];
        arr[0] = 1;

        int size = 1;

        while (size < n) {

            int[] temp = new int[n];
            int index = 0;

            // Generate odd numbers
            for (int i = 0; i < size; i++) {
                int num = 2 * arr[i] - 1;

                if (num <= n) {
                    temp[index++] = num;
                }
            }

            // Generate even numbers
            for (int i = 0; i < size; i++) {
                int num = 2 * arr[i];

                if (num <= n) {
                    temp[index++] = num;
                }
            }

            arr = temp;
            size = index;
        }

        return arr;
    }
}