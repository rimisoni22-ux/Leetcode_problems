class Solution {
    public int maxVowels(String s, int k) {
        int  count =0;
        int maxVowels =0;
        int n = s.length();
        for(int i=0;i<k;i++){
            if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                count++;
            }
        }

        maxVowels = count;
         for(int i=k;i<n;i++){
              if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                count++;
         }
            if(s.charAt(i-k)=='a'||s.charAt(i-k)=='e'||s.charAt(i-k)=='i'||s.charAt(i-k)=='o'||s.charAt(i-k)=='u'){
                count--;
         }
         maxVowels =Math.max(count,maxVowels);
         }
 return maxVowels;
    }
}