class Solution {
    public int countSubarrays(int[] nums) {
        int n = nums.length;
        int s = 0;
        List<Integer> l = new ArrayList<>();
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i = 0; i<n ; i++){
            if(hm.containsKey(nums[i])){
                s++;
            }
            hm.put(nums[i],i);
        }
        return s;
    }
}