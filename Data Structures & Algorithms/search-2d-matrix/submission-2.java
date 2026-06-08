class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for(int i=0;i<matrix.length;i++){
            if(target>=matrix[i][0] && target<=matrix[i][matrix[i].length-1]){
                int start = 0;
                int end = matrix[i].length-1;
                int mid = 0;
                while(start<=end){
                    mid = (start+end)/2;
                    if(target==matrix[i][mid]){
                        return true;
                    } else if(target < matrix[i][mid]){
                        end = mid-1;
                    } else {
                        start = mid+1;
                    }
                }
            }
        }
        return false;
    }
}
