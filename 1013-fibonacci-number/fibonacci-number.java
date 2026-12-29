class Solution {
    public int fib(int n) {
        if(n<2){
            return n;
        }
        int[]arr=new int[n+1];
        Arrays.fill(arr,-1);
        arr[0]=0;
        arr[1]=1;
        return fibo(arr,n);
    }
    public int fibo(int []arr, int n){
        if(arr[n]!=-1){
            return arr[n]; 
        }
        arr[n]=fibo(arr,n-1)+fibo(arr,n-2);
        return arr[n];
    }
}