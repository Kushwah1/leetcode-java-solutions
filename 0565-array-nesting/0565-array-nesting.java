class Solution {
    public int arrayNesting(int[] nums) {
        int length= 0;
        int k=0;
        int count=0;
        boolean []visited=new boolean[nums.length];
        for(int i=0;i<nums.length;i++){
            if(visited[i]){
                continue;
            }

            
             k=nums[i];
             count= 0;
            do{ visited[k]=true;
                k=nums[k];
                count++;
            }while(k!=nums[i]);
            if(length<count){
                length=count;
            }
           
        }
      return length;
        
    }
}