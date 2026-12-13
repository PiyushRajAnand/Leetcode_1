class Solution {
    public char shift(char alpha,int SC){
        return (char)(alpha+SC);
    }
    public String replaceDigits(String s) {
        char c[]=s.toCharArray();
        for(int i=0;i<c.length;i=i+2){
            if(i+1<c.length)
                c[i+1]=shift(c[i],(c[i+1])-'0');
        }
        return new String(c);
    }
}