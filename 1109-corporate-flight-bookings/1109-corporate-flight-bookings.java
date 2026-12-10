class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] ans=new int[n];
        int[] diff=new int[n+1];
        for(int i=0;i<bookings.length;i++){
            int startF=bookings[i][0];
            int endF=bookings[i][1];
            int seats=bookings[i][2];

            diff[startF]+=seats;
            if(endF<n) diff[endF+1]-=seats;
        }
        int sum=0;
        for(int i=1;i<=n;i++){
            sum+=diff[i];
            ans[i-1]=sum;
        }
        return ans;
    }
}