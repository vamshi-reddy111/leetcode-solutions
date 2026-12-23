class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int max=Integer.MIN_VALUE;
        int l=0;
        int r=n-1;

        while(l < r){
            int h=Math.min(height[l],height[r]);
            int b=r-l;
            int area=h*b;

            max=Math.max(max,area);
            if(height[l] <= height[r]){
                l++;

            }
            else{
                r--;
            }
        }
        return max;
    }
}