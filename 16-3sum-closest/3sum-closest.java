class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        int close=nums[0]+nums[1]+nums[2];
        for(int i = 0;i<n-2;i++){
            int l = i+1;
            int r = n-1;
            while(l<r){
                int s = nums[i]+nums[l]+nums[r];
                //update closest sum
                if(Math.abs(s-target)<Math.abs(close-target)){
                    close=s;
                }
                if(s<target){
                    l++;
                }
                else if(s>target){
                    r--;
                }else{
                    return close;
                }
            }
        }
        return close;
    }
}