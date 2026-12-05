class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int ans_sum=0;
        int max_diff=Integer.MAX_VALUE;
        for(int i=0;i<nums.length-2;i++){
            int j=i+1;
            int k=nums.length-1;
            while(j<k){
            int sum=nums[i]+nums[j]+nums[k];
            int diff=Math.abs(sum-target);
            if(diff<max_diff){
                max_diff=diff;
                ans_sum=sum;
            }
            if(sum>target){
                k--;
            }
            else if(sum<target){
                j++;
            }
            else{
                return sum;
            }
            }
            
        }
        return ans_sum;
    }
}