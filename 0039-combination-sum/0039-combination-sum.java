class Solution {
    public void solve(List<List<Integer>> list,List<Integer> ans,int[] arr,
    int target,int idx){
        if(target==0){
            list.add(new ArrayList<>(ans));
            return;
        }
        for(int i=idx;i<arr.length;i++){
            if(arr[i]>target) break;
            ans.add(arr[i]);
            solve(list,ans,arr,target-arr[i],i);
            ans.remove(ans.size()-1);
        }
    }
    public List<List<Integer>> combinationSum(int[] arr, int target) {
        List<List<Integer>> list=new ArrayList<>();
        List<Integer> ans=new ArrayList<>();
        Arrays.sort(arr);
        solve(list,ans,arr,target,0);
        return list;
    }
}