class Solution {
    public List<Long> minOperations(int[] arr, int[] queries) {
        List<Long> list=new ArrayList<>();
        Arrays.sort(arr);
        long[] prefix=new long[arr.length+1];
        for(int i=0;i<arr.length;i++){
            prefix[i+1]=prefix[i]+arr[i];
        }
        for(int n:queries){
            int l=0;
            int h=arr.length;
            while(l<h){
                int mid=l+(h-l)/2;
                if(arr[mid]<n) l=mid+1;
                else h=mid;
            }
            int idx=l;
            long left=(long)n*idx-prefix[idx];
            long right=(prefix[arr.length]-prefix[idx])-(long)n*(arr.length-idx);

            list.add(left+right);
        }
        return list;
    }
}