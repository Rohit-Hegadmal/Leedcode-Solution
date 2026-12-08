class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long tsum = 0;

        for(int num : nums)
        {
            tsum += num;
        }
        long pre = 0;
        int ans = 0;
        long mindiff = Long.MAX_VALUE;
        for(int i =0;i<n;i++)
        {
            pre += nums[i];
            long left = pre/(i+1);

            long right= 0;
            if(i < n-1)
            {
               right = (tsum - pre)/(n-i-1); 
            }
            long diff = Math.abs(left - right);
            if(diff < mindiff)
            {
                mindiff = diff;
                ans = i;
            }
        }
        return ans;
    }
}