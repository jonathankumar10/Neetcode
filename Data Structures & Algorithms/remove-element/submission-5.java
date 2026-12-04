class Solution {
    public int removeElement(int[] nums, int val) {
        int i = 0;
        int j = 0;

        while(j <= nums.length-1){
            nums[i] = nums[j];
            if(nums[i] != val){
                i++;
                j++;
            }else if(nums[j] == val){
                j++;
            }
            
        }

        return i;
    }
}