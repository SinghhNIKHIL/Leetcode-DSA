class Solution {
    public boolean divideArray(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int ele : nums) {
            if (map.containsKey(ele)) {
                int oldV = map.get(ele);
                map.put(ele, oldV + 1);
            } else
                map.put(ele, 1);

        }
        for(int ele:map.keySet()){
            if(map.get(ele)%2 != 0 ){
                return false;
            }
        }
        return true;
    }
}