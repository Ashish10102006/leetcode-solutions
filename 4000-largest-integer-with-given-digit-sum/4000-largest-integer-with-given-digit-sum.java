class Solution {
    public int largestInteger(int n, int s) {
        if(s > n*9) return -1;

        int ans=0;
        for(int i=0;i<n;i++)
        {
            int digit= Math.min(9, s);
            s-=digit;
            ans=ans*10+digit;
        }
        return ans;
    }
}