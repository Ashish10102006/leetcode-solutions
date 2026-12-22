/*
class Pair {
    char c;
    int occurance;

    Pair(char c, int occurance) {
        this.c = c;
        this.occurance = occurance;
    }
}

class Solution {
    public int minDeletion(String s, int k) {

        Map<Character, Integer> map = new HashMap<>();

        for(char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> a.occurance - b.occurance
        );

        for(var e : map.entrySet())
            pq.add(new Pair(e.getKey(), e.getValue()));

        int ans = 0;

        while(pq.size() > k) {
            ans += pq.poll().occurance;
        }

        return ans;
    }
}
*/
class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> map=new HashMap<>();
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        if(map.size()<=k){
            return 0;
        }
        List<Integer> frequencies = new ArrayList<>(map.values());
        Collections.sort(frequencies);
        int deletions = 0;
        int charactersToRemoveCount = frequencies.size() - k;
        for (int i = 0; i < charactersToRemoveCount; i++) {
            deletions += frequencies.get(i);
        }
        return deletions;
    }
}