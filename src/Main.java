public class Main {
    public static void main(String[] args) {
        int[] test = new int[] {1, 2, 6};
        System.out.println(firstLast6(test));
    }

    public static boolean firstLast6(int[] nums) {
        if(nums[0] == 6 || nums[nums.length - 1] == 6) {
            return true;
        }

        return false;
    }
}