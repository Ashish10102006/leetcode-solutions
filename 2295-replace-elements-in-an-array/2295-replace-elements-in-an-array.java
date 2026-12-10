class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        int n=nums.length;
        int m = operations.length;

        Map<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++)
        {
            map.put(nums[i],i);
        }
        for(int operation[]:operations)
        {
            int key=operation[0];
            int value=operation[1];

            int index=map.get(key);

            nums[index]=value;

            map.remove(key);

            map.put(value,index);

        }
        return nums;
    }
}