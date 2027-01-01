class Solution {
    static void  check(int[] nums, int idx,List<Integer> temp , List<List<Integer>> ans){
        //base case
        if(idx == nums.length){
            ans.add(new ArrayList(temp));
            return;
        }

        //recursion

        //don't pick 
        check(nums, idx+1, temp, ans);

        //pick 
        temp.add(nums[idx]);
        check(nums, idx + 1, temp, ans);
        temp.remove(temp.size() - 1);

    }
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> temp=new ArrayList<>();
        List<List<Integer>> ans =new ArrayList<>();
        check(nums, 0 , temp,  ans);
        return ans;
    }
}