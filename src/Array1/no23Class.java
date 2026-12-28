package Array1;

public class no23Class {
    public static void main(String[] args){
        int[] testWO = new int[] {4,5};
        int[] testWith = new int[] {1,2};

        System.out.print(no23(testWO) + " ");
        System.out.print(no23(testWith));
    }

    public static boolean no23(int[] nums) {

        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == 2 || nums[i] == 3) {
                return false;
            }
        }
        return true;
    }
}
