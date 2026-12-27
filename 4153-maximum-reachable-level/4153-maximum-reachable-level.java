class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(t > 0){
            // Break Conditions;
            if(x == 100) break;
            
            if(x < 70){
                // Insufficient Time left;
                if(t < fastRate) break;

                x += 1;
                t -= fastRate;
            }
            else{
                // Insufficient Time left;
                if(t < slowRate) break;

                x += 1;
                t -= slowRate;
            }
        }

        return x;
    }
}