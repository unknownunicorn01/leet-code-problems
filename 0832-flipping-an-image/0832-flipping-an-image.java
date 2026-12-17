class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        for(int k=0;k<image.length;k++){
            int i=0;
            int j=image[0].length-1;
            while(i<j){
                if(image[k][i] == 0) image[k][i] =1;
                else if(image[k][i] == 1) image[k][i] =0;
                if(image[k][j] == 0) image[k][j] =1;
                else if(image[k][j] == 1) image[k][j] =0;

                int temp = image[k][i];
                image[k][i] = image[k][j];
                image[k][j] = temp;
                i++;
                j--;
            }
            if(i == j){
                if(image[k][i] == 0) image[k][i] = 1;
                else if(image[k][i] == 1) image[k][i] = 0;
            }
        }
        // for(int i=0;i<image.length;i++){
        //     for(int j=0;j<image.length;j++){
        //         System.out.print(image[i][j]+" ");
        //     }
        //     System.out.println();
        // }
        return image;
    }
}