class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Arrays.sort(nums);

        // int n=nums.length;
        // int i=0;
        // int j=n-1;

        // int[] result=new int[n];

        // for(int k=0;k<n;k++){
        //     if(nums[i]+nums[j]==target){
        //         result[k]=i;

        //     }
        // }
        // return 0;

        // Arrays.sort(nums);
        // int n=nums.length;

        // int i=0;
        // int j=n-1;

        // int sum=0;
        // while(i< j){
        // sum=nums[i] + nums[j];
        // if(sum==target) return true;
        // if(sum> target){
        //     j--;
        // }else i++;
        // }
        // return false;


        Map<Integer, Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            int rem=target-nums[i];

           if( map.containsKey(rem)){
                return new int[] {map.get(rem), i};
            }

            map.put(nums[i], i);




        }
        return new int[] {-1,-1};
        

    }
}