public class DoubleElement {

    public static int twiceEle(int nums[]) {
        int count = 0;
        int candidate = 0;

        for (int i = 0; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
            }

            if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;
    }

    public static void main(String[] args) {
        int nums[] = {1, 2, 3, 1, 1, 1, 4, 5, 1};
        System.out.println(twiceEle(nums));
    }
}
