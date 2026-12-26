/*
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

// Important logic to remember
// - Appears odd number of times → Bulb is ON.
// - Appears even number of times → Bulb is OFF.
*/
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list=new ArrayList<>();
        boolean arr[]=new boolean[101];
        for(int i=0;i<bulbs.size();i++){
            int bulb=bulbs.get(i);
            arr[bulb]=!arr[bulb];
        }
        for(int i=0;i<=100;i++){

            if(arr[i]){
                list.add(i);
            }
          
        }
          return list;
    }
}