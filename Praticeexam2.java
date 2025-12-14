class practiceexam2 {
    public static void main(String args[]) {

        int arr[] = {23, 5, 5, 6, 6, 5};
        int start = 0;
        int end = arr.length - 1;

        // Reverse array using two pointers
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }

        // Print reversed array
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
