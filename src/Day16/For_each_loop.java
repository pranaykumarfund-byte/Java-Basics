package Day16;

public class For_each_loop {
    static void main() {
        int[] nums = {1,2,3,4,5,6};
//        for(int i = 0;i<nums.length;i++){
//            System.out.println(nums[i]);
//        }
//        System.out.println("Length of nums:");
//        System.out.println(nums.length );


//        for(int i = nums.length-1;i>=0;i--){
//            System.out.println(nums[i]);
//        }

        for(int elements:nums){
            System.out.println(elements);
        }
    }
}
