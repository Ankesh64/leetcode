class Solution {
    public void nextPermutation(int[] nums) {
        int idx=-1;
        for(int i=0; i<nums.length-1; i++){
            if(nums[i]<nums[i+1]){
                idx=i;
            }
        }
        if(idx==-1){
            Arrays.sort(nums);
            return;
        }
        int swapIdx = -1;
        for(int i=nums.length-1; i>idx; i--){
            if(nums[i]>nums[idx]){
                swapIdx = i;
                break;
            }
        }
        int temp = nums[idx];
        nums[idx] = nums[swapIdx];
        nums[swapIdx] = temp;

        int left = idx + 1;
        int right = nums.length - 1;

        while (left < right) {
            temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}