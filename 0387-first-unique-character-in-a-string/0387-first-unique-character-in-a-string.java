import java.util.*;

class Solution {
    public int firstUniqChar(String s) {

        HashMap<Character, Integer> hm = new HashMap<>();

        // Step 1: Count frequency
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            hm.put(ch, hm.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Find first unique character
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (hm.get(ch) == 1) {
                return i;
            }
        }

        return -1;
    }
}
        // int [] freq = new int[26];
        // char [] chars = s.toCharArray();
        // for(char c :chars){
        //     freq[c-'a']++;
        // }
        // for(int i =0;i<chars.length;i++){  
        // if(freq[chars[i]-'a']==1){
        //     return i;
        // } 
        // }
//         // return -1;    
//     }
// }