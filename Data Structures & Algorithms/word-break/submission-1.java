class Solution {
     private Map<Integer, Boolean> map;

    public boolean wordBreak(String s, List<String> wordDict) {
        map = new HashMap<>();
        map.put(s.length(), true);

        return wordBreakHelper(s,wordDict,0);
        
    }
    public boolean wordBreakHelper(String s, List<String> wordDict, int i ) {
       if(map.containsKey(i))
           return map.get(i);
       for(String str :wordDict){
           boolean b = s.startsWith(str, i);
           if(b)
               if(wordBreakHelper(s,wordDict,i+str.length())) {
                   map.put(i, true);
                   return true;
               }

       }
        map.put(i, false);
        return false;
    }
}
