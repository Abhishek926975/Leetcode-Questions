class Solution {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int n=nums.length;
        int i=0, j=n-1;

        int sum=0, count =0;


        while(i<j){
        sum=nums[i]+nums[j];

        if(sum==k){
            count ++;
            i++;
            j--;
        }
        else if(sum < k){
            i++;
        }
        else j--;
        }
        return count;
    }
}