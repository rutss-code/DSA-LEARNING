class Solution {
    public int trap(int[] height) {
        int leftmax[] = new int[height.length];
        int rightmax[] = new int[height.length];
        int max = Integer.MIN_VALUE;

        leftmax[0]=height[0];
        for(int i=1; i<height.length; i++){
            max=Math.max(height[i],leftmax[i-1]);
            leftmax[i]=max;
        }

        int n = height.length-1;
        rightmax[n]=height[n];
        for(int i=n-1; i>=0; i--){
            max=Math.max(height[i],rightmax[i+1]);
            rightmax[i]=max;
        }
        
        int width=1;
        int trappedwater=0;
        for(int i=0; i<height.length; i++){
            int waterlevel=Math.min(leftmax[i],rightmax[i]);
            trappedwater = trappedwater + (waterlevel-height[i])*width;
        }return trappedwater;
        
    }

}