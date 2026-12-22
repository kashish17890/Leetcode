class Solution {
    void solve(List<String> list,String ans,int n,int open,int close){
        if(ans.length()==n*2){
            list.add(ans);
            return;
        }
        if(n>open) solve(list,ans+'(',n,open+1,close);
        if(close<open) solve(list,ans+')',n,open,close+1);
    }
    public List<String> generateParenthesis(int n) {
        List<String> list=new ArrayList<>();
        String ans="";
        solve(list,ans,n,0,0);
        return list;
    }
}