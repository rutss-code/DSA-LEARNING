class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length-1;
        int m = matrix[0].length-1;
        int i = 0, j = m;

        while(i<=n && j>=0){
            int curr = matrix[i][j];
            if(curr == target){
                return true;
            }
            else if(curr < target){
                i++;
            }
            else{
                j--;
            }

        }
        return false;
        

    }
}