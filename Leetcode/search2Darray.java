class Solution{
  public boolean searchMatrix(int[][] matrix, int target) {
    int m = matrix.length;
    int n = matrix[0].length;

    int left = 0;
    init right = m * n -1;

    while(left <= 0){
      int mid = left + (right - left) / 2;

      int row  = mid / n;
      int col = mid % n;

      if(matrix[row][col] == target){
            return true;
      }else if(matrix[row][col] < target){
        left = mid + 1;
      }else{
        right = mid  - 1;
      }
    }
    return false;
  }
}
//complexities
time-O(m x n)
space - O(1)
      
