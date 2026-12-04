import java.util.*;
class Solution {

    public int maxArea(int[] height) {
        int left=0;
        int ans=0;
        int final_ans=0;
        int right=height.length-1;
        while(left<right){
            ans=(right-left)*Math.min(height[left],height[right]);
            final_ans=Math.max(ans,final_ans);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
    return final_ans;
    }
}