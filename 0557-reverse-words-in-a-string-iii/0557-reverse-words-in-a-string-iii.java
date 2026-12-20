class Solution {
    public String reverseWords(String s) {
          char arr [] = s.toCharArray();
           int left =0;
            int right =0;
             while(right<=arr.length){
                // ek word khatam hone  ke baad
                  if( right==arr.length|| arr[right] == ' '){
                    // reverse kar do
                    int start = left;
                    int end= right-1;
                    while(start<end){
                        char temp = arr[start];
                        arr[start] = arr[end];
                        arr[end] = temp;
                         start++;
                         end--;
            
                    }
                    left = right+1;

                  }
                   right++;
             }
       
             
        return new String(arr);
    }
}