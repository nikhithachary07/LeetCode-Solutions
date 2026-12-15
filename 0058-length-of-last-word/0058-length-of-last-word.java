class Solution {
    public int lengthOfLastWord(String s) {
        String[] words=s.trim().isEmpty()?new String[0]:s.trim().split("\\s+");
        //int max=0;
        String ans=words[words.length-1];
        return ans.length();
    }
}