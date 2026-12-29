class Solution {
    public int climbStairs(int n) {
        if(n<2){
            return n;
        }
        int [] arr= new int[n+1];
        Arrays.fill(arr, -1);
        arr[0]=1;
        arr[1]=1;
        return climb(arr, n);
    }
    public int climb(int [] arr, int n){
        if(n<2){
            return 1;
        }
        if(arr[n]!=-1){
            return arr[n];
        }
        arr[n]=climb(arr, n-1)+climb(arr,n-2);
        return arr[n];
    }
}