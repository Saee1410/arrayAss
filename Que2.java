public class Que2 {

    public static int search(int arr[], int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {4, 1, 7, 0, 2, 6};
        int key = 0;

        System.out.println("Index is: " + search(arr, key));
    }
}