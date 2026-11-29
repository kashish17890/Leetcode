class Solution {
    public void solve(List<List<Integer>> list,List<Integer> ans,boolean[] visited,
    int[] arr){
        if(ans.size()==arr.length){
            list.add(new ArrayList<>(ans));
            return;
        }
        for(int i=0;i<arr.length;i++){
            if(visited[i]) continue;

            ans.add(arr[i]);
            visited[i]=true;
            solve(list,ans,visited,arr);
            ans.remove(ans.size()-1);
            visited[i]=false;
        }
    }
    public List<List<Integer>> permute(int[] arr) {
        List<List<Integer>> list=new ArrayList<>();
        List<Integer> ans=new ArrayList<>();
        boolean[] visited=new boolean[arr.length];
        solve(list,ans,visited,arr);
        return list;
    }
}