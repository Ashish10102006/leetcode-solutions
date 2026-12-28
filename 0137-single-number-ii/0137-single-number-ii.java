class Solution {
    public int singleNumber(int[] nums) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int no:nums)
        {
            map.put(no,map.getOrDefault(no,0)+1);
        }
        for(var entry:map.entrySet())
        {
            if(entry.getValue()==1)return (int)entry.getKey();
        }
        return -1;
    }
}