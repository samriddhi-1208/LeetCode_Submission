class Solution {
    public int minOperations(int[] nums) {
       int c=0;
       int f=0;
    int n = nums.length;
    for(int i =0;i<n;i++){
        int curr=nums[i];
        if(f==1){
            curr=1-curr;
        }
        if(curr==0){
            c++;
            f=1-f;
        }
    } 
    return c;
    }
}