class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for(int i = 0; i < n; i++){
            if(lights[i] > 0){
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left] += 1;
                diff[right + 1] -= 1;
            }
        }

        int darkCount = 0;
        int result = 0;
        int coverage = 0;

        for(int i = 0; i < n; i++){
            coverage += diff[i];

            if(coverage == 0){
                darkCount++;
            }else{
                int k = (darkCount + 2) / 3;
                result += k;
                darkCount = 0;
            }
        }

        result += (darkCount + 2) / 3;

        return result;
    }
}