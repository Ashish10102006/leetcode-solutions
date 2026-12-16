class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int i=0,result=1,prevLength=0;

        while(i<n)
        {
            int j=i;

            while(j+1<n && nums[j]<=nums[j+1]) 
            j++;        

            int len=j-i+1;

            // Case 1: Extend by one
            result = Math.max(result, Math.min(len + 1, n));

            // Case 2: Explore merging
            if(i>=2)
            {
                boolean changeLeft = nums[i-2] <= nums[i];

                boolean changeCurr = i+1 < n &&
                                     nums[i-1] <= nums[i+1];

                if (changeLeft || changeCurr)
                    result = Math.max(result, prevLength + len);
            }

            prevLength=len;
            i=j+1;
        }
        return result;
    }
}