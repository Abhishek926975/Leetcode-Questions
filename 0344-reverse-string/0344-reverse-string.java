class Solution {
    public void reverseString(char[] s) {
        
        StringBuilder s1= new StringBuilder(new String (s));
        s1.reverse();
        String reversed= s1.toString();
        for(int i=0;i<s.length;i++){
            s[i]=reversed.charAt(i);
        }


    }
}