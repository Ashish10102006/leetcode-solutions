class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();

        Map<Integer,Integer> map = new HashMap<>();

        for(int bulb:bulbs)
        {
            map.put(bulb,map.getOrDefault(bulb,0)+1);
        }
        for(var ele:map.entrySet())
        {
            if(ele.getValue()%2==1) ans.add(ele.getKey());
        }

        Collections.sort(ans);
        return ans;
    }
}
/*
Important logic to remember
- Appears odd number of times → Bulb is ON.
- Appears even number of times → Bulb is OFF.
*/