class Solution {
    public int countGoodSubstrings(String s) {
        int n = s.length();
       int count=0;
        if(s.length()<3) return 0;
        for(int i=0;i<=s.length()-3;i++){
        char x= s.charAt(i);
            char y= s.charAt(i+1);
            char z = s.charAt(i+2);
            if(x!= y && y!= z && x!=z){
                count++;
            }

            }
        
        return count;
        
    }
}