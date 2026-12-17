class Solution {
    public boolean binarySearch(int[] arrs, int target) {
        int low = 0;
        int high = arrs.length - 1;
        while(low <= high) {
            int mid = low + (high - low) / 2;
            if(arrs[mid] == target) return true;

            if(arrs[mid] < target) {
                low = mid + 1;
            } else high = mid - 1;
        }
        return false;
    }
    public boolean searchMatrix(int[][] matrix, int target) {
        for(int i = 0; i < matrix.length; i++) {
            if(matrix[i][matrix[i].length - 1] >= target) {
                return binarySearch(matrix[i], target);
            }
        }
        return false;
    }
}
