class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       HashMap<Integer, Integer> map = new HashMap<>();

       for(int i = 0; i < bulbs.size(); i++){
            if(map.containsKey(bulbs.get(i))){
                int value = map.get(bulbs.get(i)) == 1 ? 0 : 1;
                map.put(bulbs.get(i), value);
            }else{
                map.put(bulbs.get(i), 1);
            }
       }

       ArrayList<Integer> list = new ArrayList<>();

       for(int key: map.keySet()){
            if(map.get(key) == 1){
                list.add(key);
            }
       }

       Collections.sort(list);

       return list;
    }
}