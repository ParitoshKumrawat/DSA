class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;

        for(int i = 0; i < n; i++){
            nums[i] = (int)Math.pow(nums[i], 2);
        }

         mergeSort(nums, 0, n - 1);

         return nums;
    }

    private void mergeSort(int[] arr, int left, int right){
        if(left >= right){
            return;
        }

        int mid = left + (right - left)/2;

        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);

        merge(arr, left, mid, right);
    }

    private void merge(int[] arr, int left, int mid, int right){
        int i = left;
        int j = mid + 1;

        int[] temp = new int[right - left + 1];
        int k = 0;

        while(i <= mid && j <= right){
            if(arr[i] <= arr[j]){
                temp[k++] = arr[i++];
            }else{
                temp[k++] = arr[j++];
            }
        }

        while(i <= mid){
            temp[k++] = arr[i++];
        }

        while(j <= right){
            temp[k++] = arr[j++];
        }

        int ind = 0;

        for(int n: temp){
            arr[ind + left] = n;
            ind++;
        }
    }
}