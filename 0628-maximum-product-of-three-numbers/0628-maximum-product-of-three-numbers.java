import java.util.*;

class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        int product1 = nums[n-1] * nums[n-2] * nums[n-3];

        int product2 = nums[0] * nums[1] * nums[n-1];

        return Math.max(product1, product2);
    }
}
/*
class Solution {
    public int maximumProduct(int[] nums) {
        
        if(nums.length == 3)return nums[0]*nums[1]*nums[2];

        PriorityQueue<Integer> pq1 = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> pq2 = new PriorityQueue<>();


        for(int no:nums)
        {
            pq1.add(no);
            pq2.add(no);
        }

        // Get three largest numbers
        int L1 = pq1.poll();
        int L2 = pq1.poll();
        int L3 = pq1.poll();

        int ans1 = L1 * L2 * L3;

        // Get two smallest numbers
        int S1 = pq2.poll();
        int S2 = pq2.poll();

        int ans2 = S1 * S2 * L1;

        return Math.max(ans1, ans2);
    }
}

*/

/*
Possibility 1: Three largest numbers : L1*L2*L3
Possibility 2: Two smallest + largest : S1*S2*L1

MAX(Possibility 1 , Possibility 2)
*/