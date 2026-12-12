class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        paragraph=paragraph.toLowerCase().replaceAll("[^a-z0-9\\s]", " ");
        String words[]=paragraph.split("\\s+");
        HashSet<String> set=new HashSet<>();
        Map<String,Integer> map=new HashMap<>();

        for(String word:banned){
           set.add(word);
        }
        for(String word:words){
            if(word.isEmpty() ||set.contains(word)){
                continue;
            }
            map.put(word,map.getOrDefault(word,0)+1);
        }
        String maxWord="";
        int count=0;
        
        for(String word:map.keySet()){
              if (map.get(word) > count) {
                count = map.get(word);
                maxWord = word;
            }
        }
        return maxWord;
    }
}