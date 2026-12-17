class Solution {
    public int maxArea(int[] height) {
        int left=0;
        int right=height.length-1;
        int maxw=0;
        while(left<right)
        {
            int w=right-left;
            int currheight=Math.min(height[left],height[right]);
            int curarea=w*currheight;
            maxw=Math.max(maxw,curarea);
            if(height[left]<height[right])
            {
                left++;
            }
            else
            {
                right--;
            }
        }
        return maxw;
    }
}