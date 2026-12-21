class Solution {
    public int[] leftRightDifference(int[] arr) {
        int total=0;
        for(int i=0;i<arr.length;i++){
            total+=arr[i];
        }
        int[] prefix=new int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
        int[] ans=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            int right=total-prefix[i];
            int left=prefix[i]-arr[i];
            ans[i]=Math.abs(left-right);
        }
        return ans;
    }
}