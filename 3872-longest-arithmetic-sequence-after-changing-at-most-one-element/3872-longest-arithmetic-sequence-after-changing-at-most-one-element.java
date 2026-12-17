class Solution {
    public int longestArithmetic(int[] nums) {
        
        int n=nums.length;

        if(n<=2) return n;

        int ans=2;
        int len=2;

        // Exploring all +1 arithmetic subarrays
        for(int i=2;i<n;i++)
        {
            if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2])
                len++;
            else 
                len=2;

            ans=Math.max(ans,Math.min(len+1,n));
        }

        // Exploring merge cases
        for(int i=1;i<n-1;i++)
        {
            int gap=nums[i+1]-nums[i-1];

            if(gap%2!=0)
                continue;

            int d=gap/2;

            if(nums[i]-nums[i-1]==d)
                continue;

            // Exploring left side
            int left=1;

            for(int j=i-1;j>=1;j--)
            {
                if(nums[j]-nums[j-1]==d)
                    left++;
                else
                    break;
            }

            // Exploring right side
            int right=1;

            for(int j=i+1;j<n-1;j++)
            {
                if(nums[j+1]-nums[j]==d)
                    right++;
                else
                    break;
            }

            ans=Math.max(ans,left+1+right);
        }

        return ans;
    }
}
//always form an arithmetic subarray of length 2