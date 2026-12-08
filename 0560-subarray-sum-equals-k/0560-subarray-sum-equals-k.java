class Solution {
    public int subarraySum(int[] nums, int k) {

        //Brute Force Opproach

        // int n = nums.length;

        // int count = 0;
        // for (int i = 0; i < n; i++) {

        //     int sum = 0;
        //     for (int j = i; j < n; j++) {

        //         sum += nums[j];

        //         if (sum == k) {
        //             count++;
        //         }

        //     }
        // }
        // return count;

        //TC: O(n*n);
        //SC: O(1);

        //Optimal Appraoch Using Prefix sum 


        // int n=nums.length;

        // int[] prefixSum= new int[n];

        // prefixSum[0]= nums[0];

        // for(int i=1;i<n;i++){
        //     prefixSum[i] = prefixSum[i -1  ]  + nums[i ] ;
        // }

        // int count = 0;

        // for(int i =0;i<n;i++){
            
        //     for(int j=0;j<=i;j++){
        //         int sum  = (j==0) ? prefixSum[i] : prefixSum[i] - prefixSum[j - 1];
        //         if(sum==k) count ++;
        //     }
        // }



        // return count;


        //Using the Hashmap
        int n= nums.length;
        HashMap < Integer, Integer> count =new HashMap<>();
        count.put(0, 1);

        int isrunningsum=0;
        int result=0;

        for(int i=0;i<n;i++){

            isrunningsum+= nums[i];

            result += count.getOrDefault(isrunningsum -k, 0 );

            count.put(isrunningsum, count.getOrDefault(isrunningsum, 0 ) + 1);
        }
        return result;
    }
}