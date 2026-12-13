class Solution {
    public String replaceDigits(String s) {

        int n=s.length();
        StringBuilder ans=new StringBuilder();

        for(int i=0;i<n;i++)
        {
            if(i%2==1)
            {
                ans.append(shift(s.charAt(i-1),s.charAt(i)-'0'));
            }
            else
            {
                ans.append(s.charAt(i));
            }
        }  
        return ans.toString();   
    }
    public char shift(char c,int no)
    {
        int next_ascii=(int)c + no;

        return (char)next_ascii;
    }
}