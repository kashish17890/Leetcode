class Solution {
    public void solve(List<List<Integer>> list,List<Integer> ans,int k,int n,int idx,
    boolean[] visited){
        if(k==ans.size()){
            list.add(new ArrayList<>(ans));
            return;
        }
        for(int i=idx;i<=n;i++){
            if(visited[i]) continue;
            ans.add(i);
            visited[i]=true;
            solve(list,ans,k,n,i+1,visited);
            ans.remove(ans.size()-1);
            visited[i]=false;
        }
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> list=new ArrayList<>();
        List<Integer> ans=new ArrayList<>();
        boolean[] visited=new boolean[n+1];
        solve(list,ans,k,n,1,visited);
        return list;
    }
}