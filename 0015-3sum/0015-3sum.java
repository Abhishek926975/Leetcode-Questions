class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        // int n =nums.length;
        // Set<List<Integer>> st =new HashSet<>();
        // Arrays.sort(nums);

        // for(int i=0;i<n;i++){
        //         for(int j=i+1;j<n;j++){
        //             int sum=0;
        //             for(int k= j+1; k<n;k++){
        //                 sum= nums[i]+nums[j]+nums[k];
        //                 if(sum==0){
        //                     List<Integer> temp=Arrays.asList(nums[i],nums[j],nums[k]);
        //                     st.add(temp);
        //                 }
        //             }

        //         }


        //     }
        //     List<List<Integer>> ans =new ArrayList<>();

        //     for(List<Integer> it: st){
        //         ans.add(it);
        //     }

        //     return ans;

        Arrays.sort(nums);

        List<List<Integer>> ans =new ArrayList<>();

        int n =nums.length;
        
        for(int i=0;i<n-2;i++){
           // int sum=0;
            int j=i+1, k=n-1;


            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];

                if(sum > 0 ) k--;
                else if(sum < 0) j++;
                else{
                    List<Integer> temp=Arrays.asList(nums[i],nums[j],nums[k]);
                    ans.add(temp);

                    while(j<k &&nums[j] ==nums[j+1]) j++;
                    while(j<k && nums[k]==nums[k-1]) k--;
                    j++;
                    k--;
                }
            }
                while(i<n-2 && nums[i] == nums[i+1] ) i++;
        }

        return ans;



        }
    }
