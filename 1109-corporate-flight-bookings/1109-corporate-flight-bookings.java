class Solution {
    public int[] corpFlightBookings(int[][] arr, int n) {
        int[] ans=new int[n];
        int[] diff=new int[n+1];
        for(int i=0;i<arr.length;i++){
            int l=arr[i][0];
            int r=arr[i][1];
            int m=arr[i][2];

            diff[l]+=m;
            if(r<n) diff[r+1]-=m;
        }
        int sum=0;
        for(int i=1;i<=ans.length;i++){
            sum+=diff[i];
            ans[i-1]=sum;
        }
        return ans;
    }
}