class Solution {
    public int[] numberOfPairs(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int ele:nums){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        int pairs=0;
        int leftover=0;
        for(int ele:map.keySet()){
            int freq=map.get(ele);

            pairs+=freq/2;
            leftover+=freq%2;
        }
        return new int[]{pairs,leftover};
    }
}