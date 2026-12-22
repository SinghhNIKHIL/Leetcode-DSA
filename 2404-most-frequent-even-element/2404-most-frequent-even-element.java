class Solution {
    public int mostFrequentEven(int[] nums) {
     HashMap<Integer,Integer> map=new HashMap<>();
     for(int ele:nums){
        if(map.containsKey(ele)){
            int oldV=map.get(ele);
            map.put(ele,oldV+1);
        }
        else{
            map.put(ele,1);
        }
     }
     int maxFreq=0;
     int ans=-1;

     for(int ele:map.keySet()){
        if(ele%2==0){
            int freq=map.get(ele);
            if(freq>maxFreq){
                maxFreq=freq;
                ans=ele;
            }
            else if(freq==maxFreq&&ele<ans){
                ans=ele;
            }
        }
     } 
     return ans; 
    }
}