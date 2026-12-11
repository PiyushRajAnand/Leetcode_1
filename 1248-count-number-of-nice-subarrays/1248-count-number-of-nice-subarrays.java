class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int result=0;
        int l=0;
        int count=0;
        int ok=0;
        for(int r=0;r<nums.length;r++){
            if(nums[r]%2!=0){
                ok++;
                count=0;
            }
            while(ok==k){
                if(nums[l]%2!=0){
                    ok--;
                }
                l++;
                count++;
            }
            result+=count;
        }
        return result;
    }
}