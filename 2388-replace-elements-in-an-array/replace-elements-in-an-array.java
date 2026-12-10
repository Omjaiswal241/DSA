class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            hm.put(nums[i],i);
        }
        int res[]=nums.clone();
        for(int i=0;i<operations.length;i++)
        {
            int prev_key=hm.get(operations[i][0]);
            res[prev_key]=operations[i][1];
            hm.remove(operations[i][0]);
            hm.put(operations[i][1],prev_key);
        }
        return res;
    }
}