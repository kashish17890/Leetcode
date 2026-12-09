class Solution {
    public int[] corpFlightBookings(int[][] arr, int n) {
        int[] diff=new int[n+1];
        for(int i=0;i<arr.length;i++){
            int l=arr[i][0];
            int r=arr[i][1];
            int t=arr[i][2];
            diff[l]+=t;
            if(r<n) diff[r+1]-=t;
        }
        int sum=0;
        int[] ans=new int[n];
        for(int i=1;i<=n;i++){
            sum+=diff[i];
            ans[i-1]=sum;
        }
        return ans;
    }
}