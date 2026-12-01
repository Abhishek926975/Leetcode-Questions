class Solution {
    public int nthUglyNumber(int n) {
        int[] ug =new int[n];
        ug[0]=1;

        int i2=0, i3=0, i5=0;

        for(int i=1;i<n;i++){

            int next2=ug[i2] * 2;
            int next3=ug[i3] * 3;
            int next5=ug[i5] * 5;




        ug[i] = Math.min(next2, Math.min(next3, next5));


        if(ug[i] == next2) i2++;
        if(ug[i] == next3) i3++;
        if(ug[i] == next5) i5++;

        }

        return ug[n-1];


    }
}
//Brute Force

// class Solution {
//     public int nthUglyNumber(int n) {
//         int count = 0;
//         int N=1;

//         while(count < n){
            
//             int temp=N;
//             while(temp%2==0) temp/=2;
//             while(temp%3==0) temp/=3;
//             while(temp%5==0) temp/=5;

//             if(temp==1){
//                 count++;
//                 N++;
//             }

          


//         }
//         return N-1;
//     }
// }