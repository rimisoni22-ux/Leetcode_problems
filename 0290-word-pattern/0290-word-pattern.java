class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] arr = s.split(" ");
        HashMap<Character, String> map = new HashMap<>();
        if(pattern.length() != arr.length) {
            return false;
        }
        for(int i=0;i<pattern.length();i++){
             char ch = pattern.charAt(i);
             //check the key if exist
            if(map.containsKey(ch)){
                //then check the value
                if(!map.get(ch).equals(arr[i])){
                    return false;
                }             
            }
             //check if key will not exist into our map
            
               else{ 
                //duplicate word ki mapping check karta hai.dog agr multiple tomes aagya to
                if(map.containsValue(arr[i])) {
                    return false;
                }

                map.put(ch, arr[i]);
        }
        }
    
        return true;
    }
}