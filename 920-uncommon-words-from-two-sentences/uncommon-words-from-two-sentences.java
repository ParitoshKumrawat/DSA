class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String[] split1 = s1.split(" ");
        String[] split2 = s2.split(" ");

        HashMap<String, Integer> hm = new HashMap<>();

        int i = 0, j = 0;

        while(i < split1.length || j < split2.length ){
           if(i < split1.length){
             hm.put(split1[i], hm.getOrDefault(split1[i], 0) + 1);
            }

            if(j < split2.length ){
              hm.put(split2[j], hm.getOrDefault(split2[i], 0) + 1);
            }

            i++;
            j++;
        }

        System.out.println(hm);

        String res = "";

        for(String s: hm.keySet()){
          if(hm.get(s) == 1){
            res += s + " ";
          }
        }

        if(res.length() == 0)return new String[0];

        return res.split(" ");
    }
}