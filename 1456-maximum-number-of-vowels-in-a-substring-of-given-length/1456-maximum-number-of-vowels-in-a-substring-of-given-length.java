class Solution {
    public int maxVowels(String s, int k) {
        int  count =0;
        int maxVowels =0;
        int  n = s.length();
          for(int i=0;i<k;i++){
            if(vowelCount(s.charAt(i))){
                count++;
            }
          }
          maxVowels = count;
           for(int i=k;i<n;i++){
              if(vowelCount(s.charAt(i))){
                count++;
            }
                if(vowelCount(s.charAt(i-k))){
                count--;
            }  
             maxVowels =Math.max(count,maxVowels);
           }
           return maxVowels;   
    }

public boolean vowelCount(char c){
    return c=='a'||c=='e'||c=='i'||c=='o'||c=='u';
}
}