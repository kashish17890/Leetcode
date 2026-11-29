class Solution {

    public void combsum2(int[] arr, int target, List<List<Integer>> list,
    List<Integer> ans, int idx){
        if(target==0){
            list.add(new ArrayList<Integer>(ans));
            return;
        }

        for(int i=idx;i<arr.length;i++){

            if(i>idx && arr[i]==arr[i-1]) continue;
            if(arr[i]>target) break;

            ans.add(arr[i]);
            combsum2(arr,target-arr[i],list,ans,i+1);
            ans.remove(ans.size()-1);
        }
    }
    
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> list=new ArrayList<>();
        List<Integer> ans=new ArrayList<>();
        combsum2(candidates,target,list,ans,0);
        return list;
    }
}