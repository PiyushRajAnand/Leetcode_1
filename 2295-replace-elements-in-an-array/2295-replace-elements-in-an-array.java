class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],i);
        }
        for(int[] o:operations){
            int k=hm.get(o[0]);
            nums[k]=o[1];
            hm.put(o[1],k);
        }
        return nums;
    }
}