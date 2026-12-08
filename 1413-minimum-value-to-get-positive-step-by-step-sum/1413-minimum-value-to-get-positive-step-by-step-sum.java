class Solution {
    public int minStartValue(int[] nums) {
        
        int prefix=0;
        int minprefix=0;

        for(int num: nums){
            prefix += num;
            minprefix = Math.min( minprefix, prefix);
        }

        return Math.max(1, 1 - minprefix);
    }
}