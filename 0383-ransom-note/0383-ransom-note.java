class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
       HashMap <Character,Integer> map = new HashMap<>();

        //chat ch = push.charAt();
 

        // Step 1: Count frequency of characters in magazine
        for (int i = 0; i < magazine.length(); i++) {
            char ch = magazine.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Check characters required by ransomNote
        for (int i = 0; i < ransomNote.length(); i++) {
            
            //character present at index i in ransomNote and store it in the variable ch
            char ch = ransomNote.charAt(i);

            if (!map.containsKey(ch) || map.get(ch) == 0) {
                return false;
            }
           //It decreases the frequency of a character by 1 after using it.
            map.put(ch, map.get(ch) - 1);
        }

        return true;
   

    }
}