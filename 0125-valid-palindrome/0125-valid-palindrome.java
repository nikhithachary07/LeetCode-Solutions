class Solution {
    public boolean isPalindrome(String s) {
        String str=s.toLowerCase();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<str.length();i++)
        {
            char c=str.charAt(i);
            if((c>=97 && c<=122)||(c>='0' && c<='9'))
            {
                sb.append(c);
            }
        }
        String org=new String(sb.toString());
        sb=sb.reverse();
        String res=new String(sb.toString());
        if(org.equals(res))
        return true;
        return false;
    }
}