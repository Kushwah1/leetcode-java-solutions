// class Solution {
//     public boolean isMonotonic(int[] nums) {
//         int n=nums.length;
//         boolean result=true;
//         int a=0;
//         if(n==0||n==1||n==2){
//             result= true;
//         }
//         else if(nums[a]==nums[a+1]){
//             if(n>2){
//                 a=1;
//             }
//             for(int i=0;i<n-1;i++){
//                 if(nums[i]==nums[i+1]){
//                     a++;

//                 }else break;
//             }
//             if(a>=3){
//                 a=a-1;
//             }
            
//             result=true;
            
//         }
        

//         if(n!=1 && a<n-2){
//         if(nums[a]<nums[a+1]){
//         for(int i=a;i<n-1;i++){
//             if(nums[i]==nums[i+1]){
//                 result=true;
//             }
            
//             else {
//                 if (nums[i]>nums[i+1]){
//                 result= false;
//                 break;}
//             }          
           
//         }
//         }else   {
           
//         for(int i=a;i<n-1;i++){
//             if(nums[i]==nums[i+1]){
//             result=true;
//             }
//             else {
//                 if(nums[i]<nums[i+1]){
//                 result=false;
//                 break;}
//             }          
           
//         }
//         }
//         }
//         return result;
//     }
// }

class Solution {
    public boolean isMonotonic(int[] nums) {

        boolean increasing = true;
        boolean decreasing = true;

        for (int i = 0; i < nums.length - 1; i++) {

            if (nums[i] > nums[i + 1]) {
                increasing = false;
            }

            if (nums[i] < nums[i + 1]) {
                decreasing = false;
            }
        }

        return increasing || decreasing;
    }
}