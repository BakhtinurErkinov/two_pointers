public class Main {
    public static void main(String[] args) {
        int[] nums = new int[] {1, 1, 1, 2, 2, 3, 3, 3, 3};


        int j = 1;
        for (int i = 0; i < nums.length - 1; i++) {
            int s = i + 1;
            if (nums[i] != nums[s]) {
                nums[j] = nums[s];
                j++;
            }
        }

        System.out.print("[");
        for (int i = 0; i < j; i++) {
            System.out.print(i < (j - 1) ? nums[i] + ", " : nums[i]);
        }
        System.out.println("]");

    }
}
