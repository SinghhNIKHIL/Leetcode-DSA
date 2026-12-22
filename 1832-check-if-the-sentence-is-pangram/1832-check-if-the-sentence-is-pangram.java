class Solution {
    public boolean checkIfPangram(String sentence) {
        HashSet<Character> set = new HashSet<>();
        //adding char in the set
        for(char ch:sentence.toCharArray()){
            set.add(ch);
        }
        //checking the size of set
        if(set.size()==26) return true;
        else return false;
    }
}