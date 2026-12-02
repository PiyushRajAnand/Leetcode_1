class Solution {
    public boolean divideArray(int[] nums) {
        // Map<Integer, Integer> counter = new HashMap<>();
        // for (int num : nums) {
        //     counter.put(num, counter.getOrDefault(num, 0) + 1);
        // }
        
        //      if (count % 2 != 0) {
        //         return false;
        //     }
        // }
        
        // return true;
        int n[]=new int[10000];
        for(int i=0;i<nums.length;i++){
            n[nums[i]]++;
        }
        for(int i=0;i<n.length;i++){
            if(n[i]%2!=0){
                return false;
            }
        }
        return true;
    }
    
}