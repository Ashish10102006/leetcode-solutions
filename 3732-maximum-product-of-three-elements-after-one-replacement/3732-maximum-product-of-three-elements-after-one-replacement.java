class Solution {
    public long maxProduct(int[] nums) {
        
        long ans=1;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        
        for(int no:nums)
        {
            if(no<0) pq.add(-no);
            else pq.add(no);
        }
        for(int i=1;i<=2;i++)
        {
            ans*=(long)pq.poll();
        }
        return ans*100000;
    }
}