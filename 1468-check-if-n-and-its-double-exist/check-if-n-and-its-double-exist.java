class Solution {
    public boolean checkIfExist(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;

        for(int i = 0; i < n -1; i++){
            int left = 0;
            int right = n - 1;

            while(left <= right){
              if(left == i){
                left++;
                continue;
              }

              if(right == i){
                right--;
                continue;
              }

              long tar = 2L * arr[i];

              if(arr[left] == tar || arr[right] == tar){
                return true;
              }

              if(arr[left] < tar){
                left++;
              }else{
                right--;
              }
            }
        }

        return false;
    }
}