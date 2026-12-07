class Solution {
    public int calPoints(String[] operations) {
        ArrayList<Integer> records = new ArrayList<>();

        for(int i = 0; i < operations.length; i++){
            char ch = operations[i].charAt(0);

            if(Character.isDigit(ch) || ch == '-'){

              int n = Integer.parseInt(operations[i]);
              records.add(n);

            }else if(ch == 'C'){

              records.remove(records.size() - 1);

            }else if(ch == 'D'){

              int n = records.get(records.size() - 1) * 2;
              records.add(n);

            }else if(ch == '+'){

                int n = records.get(records.size() - 1) + records.get(records.size() - 2);
                records.add(n);

            }
        }

        int sum = 0;

        for(int n: records){
            sum += n;
        }

        return sum;
    }
}