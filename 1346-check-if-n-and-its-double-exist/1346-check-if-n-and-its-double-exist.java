class Solution {
    public boolean checkIfExist(int[] arr) {
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                if(i != j && (arr[i] == 0 && arr[j] == 0)) return true;
                if(i != j && (arr[i] != 0 || arr[j] != 0)){
                    if(arr[i] == 2*arr[j] || arr[j] == 2*arr[i]) return true;
                }
            }
        }
        return false;
    }
}