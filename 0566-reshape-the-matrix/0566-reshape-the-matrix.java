class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        if(mat.length*mat[0].length != r*c) return mat;
        int[][] result = new int[r][c];
        int x = 0;
        int z = 0;
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                if(z == c) {
                    z = 0;
                    x++;
                }
                result[x][z++] = mat[i][j];
            }
        }
        return result;
    }
}