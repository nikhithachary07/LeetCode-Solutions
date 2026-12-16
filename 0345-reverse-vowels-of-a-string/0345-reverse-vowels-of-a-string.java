class Solution {
    public String reverseVowels(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c=='A'||c=='E'||c=='I'||c=='O'||c=='U'||c=='a'||c=='i'||c=='e'||c=='o'||c=='u')
            sb.append(c);
        }
        sb=sb.reverse();
        StringBuilder res=new StringBuilder();
        int idx=0;
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c=='A'||c=='E'||c=='I'||c=='O'||c=='U'||c=='a'||c=='i'||c=='e'||c=='o'||c=='u')
            {
            res.append(sb.charAt(idx++));
            }
            else
            res.append(c);

        }
        return res.toString();
    }
}