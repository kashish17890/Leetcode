class Solution {
    public int[] productExceptSelf(int[] arr) {
        int product = 1;
        int count = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 0) count++;
            else product *= arr[i];
        }

        int[] ans = new int[arr.length];

        if(count > 1) return ans;

        for(int i = 0; i < arr.length; i++){
            if(count == 1){
                if(arr[i] == 0) ans[i] = product;
            }
            else{
                ans[i] = product / arr[i];
            }
        }

        return ans;
    }
}