class Solution {
    public String[] sortPeople(String[] n, int[] h) {
        HashMap<Integer,String> map = new HashMap<>();
        for(int i=0;i<h.length;i++ ){
            map.put(h[i],n[i]);
        }
        Arrays.sort(h);
        String[]  ans =new String[n.length];
        int i=0;
        for(int j=h.length-1;j>=0;j--){
            ans[i] = map.get(h[j]);
            i++;
        }
        return ans;
    }
}