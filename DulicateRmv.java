

class Solution {
    public static int singleNumber(int[] nums) {
        int res=0;
        for(int num: nums){
            res ^= num;

        }
        return res;
    }
    public static void main(String[] args){
        int[] nums ={4,2,4,5,6,5,2};
        int singleNum = singleNumber(nums);

        System.out.println("The single number is: " + singleNum);


    }
}
