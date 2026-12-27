class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(t > 0){
            // Break Conditions;
            if(x == 100) break;

            if(x < 70){
                // Insufficient Time left;
                if(t < fastRate) break;

                t -= fastRate;
                x += 1;
            }
            else{
                // Insufficient Time left;
                if(t < slowRate) break;

                t -= slowRate;
                x += 1;
            }
        }

        return x;
    }
}