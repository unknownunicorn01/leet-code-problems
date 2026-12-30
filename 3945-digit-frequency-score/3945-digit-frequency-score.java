class Solution {
    public int digitFrequencyScore(int n) {
        HashMap<Integer,Integer> map = new HashMap<>();
        while(n > 0){
            int num = n%10;
            if(map.containsKey(num)){
                map.put(num,map.get(num)+1);
            }
            else{
                map.put(num,1);
            }
            n /= 10;
        }
        int result = 0;
        for(int key : map.keySet()){
            result += key*map.get(key);
        }
        return result;
    }
}