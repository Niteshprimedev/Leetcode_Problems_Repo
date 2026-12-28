/*
class Solution {
    private int getWorkingBulbMax(int idx, int v){
        return Math.max(0, idx - v);
    }

    private int getWorkingBulbMin(int n, int idx, int v){
        return Math.min(n - 1, idx + v);
    }

    public int minLights(int[] lights) {
        int n = lights.length;

        int[] markedLights = new int[n];
        for(int idx = 0; idx < n; idx++){
            int currLight = lights[idx];

            if(currLight > 0){
                int maxRange = getWorkingBulbMax(idx, currLight);
                int minRange = getWorkingBulbMin(n, idx, currLight);

                markedLights[maxRange] = minRange;
                markedLights[minRange] = minRange;
            }
        }
        
        int markedIdx = 0;

        while(markedIdx < n){
            int workingBulbRange = markedLights[markedIdx];

            if(workingBulbRange > 0){
                while(markedIdx <= workingBulbRange){
                    markedLights[markedIdx] = workingBulbRange;
                    markedIdx += 1;
                }
            }
            else{
                markedIdx += 1;
            }
        }

        int idx = 0;
        int prevLight = -1;

        while(idx < n){
            int workingBulb = markedLights[i];

            if(workingBulb == 0){

            }
        }
    }
}
*/

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] blub = new int[n+1];
        
        for(int i =0;i<n;i++){
            if(lights[i] == 0) continue;

            int left =Math.max(0,i-lights[i]);
            int right = Math.min(n-1 , i+lights[i]);

            blub[left]++;
            blub[right+1]--;
        }
         boolean[] visible = new boolean[n];
        int active = 0;
        for (int i = 0; i < n; i++) {

            active += blub[i];

            visible[i] = active > 0;
        }
        int answer = 0;
        for(int i =0;i<n;i++){
            if(!visible[i]){
                answer++;

                i+=2;
            }
        }
        return answer;
    }
}