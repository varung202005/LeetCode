class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int area=0;
        int curr=0;
        int left=0;
        int right=n-1;
        while(left<=right){
            curr=(right-left)*Math.min(height[left],height[right]);
            area=Math.max(area,curr);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return area;
    }
}