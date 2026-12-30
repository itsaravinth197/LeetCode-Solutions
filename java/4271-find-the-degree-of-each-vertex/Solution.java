class Solution {
    public int[] findDegrees(int[][] matrix) {
        int deg[]= new int[matrix.length];
        for (int i =0; i < matrix.length ; i++){
            for(int j =0; j< matrix[i].length; j++){
                deg[i] = deg[i] + matrix[i][j];
            }
        }
    return deg;
    }
}