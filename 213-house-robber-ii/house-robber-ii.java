class Solution {
    public int rob(int[] nums) {
        
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        int [] arr1=new int[n-1];
        int [] arr2=new int [n-1];
        for(int i=0;i<n;i++){
            if(i!=0){
                arr1[i-1]=nums[i];
            }
            if(i!=n-1){
                arr2[i]=nums[i];
            }
            
        }
        return Math.max(rob2(arr1),rob2(arr2));

    }

    public int rob2(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        int prev=nums[0];
        int prev2=0;
        int curr=nums[0];
        for(int i=1; i<nums.length; i++){
            int take=nums[i];
            if(i>1){
                take+=prev2;
            }
            int ntake=prev;
            curr=Math.max(take,ntake);
            prev2=prev;
            prev=curr;
        }
        return curr;
    }
}
