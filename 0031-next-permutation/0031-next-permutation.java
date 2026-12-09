class Solution {
    public void nextPermutation(int[] nums) {
        int pivot=-1;
        for(int i=0; i<nums.length-1; i++){
            if(nums[i]<nums[i+1]){
                pivot=i;
            }
        }
        if(pivot==-1){
            Arrays.sort(nums);
            return;
        }
        int swapIdx = -1;
        for(int i=nums.length-1; i>pivot; i--){
            if(nums[i]>nums[pivot]){
                swapIdx=i;
                int temp = nums[pivot];
                nums[pivot] = nums[swapIdx];
                nums[swapIdx] = temp;
                break;
            }
        }

        int left = pivot + 1;
        int right = nums.length - 1;

        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}