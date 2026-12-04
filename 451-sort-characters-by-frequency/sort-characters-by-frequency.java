class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        List<Character> chars = new ArrayList<>(map.keySet());

        chars.sort((a,b) -> {
            if(!map.get(a).equals(map.get(b))){
                return map.get(b) - map.get(a);
            }
            else{
                return a-b;
            }
        });

        StringBuilder result = new StringBuilder();

        for(int i = 0; i < chars.size(); i++){
            char ch = chars.get(i);
            for(int j = 0; j < map.get(ch); j++){
                result.append(ch);
            }
        }

        return result.toString();
    }
}