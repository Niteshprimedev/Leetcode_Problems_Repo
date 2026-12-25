class Solution {
    public int maxScore(int[] cardPoints, int k) {
        /*
        int totalPoints = 0;

        for(int card : cardPoints){
            totalPoints += card;
        }

        int n = cardPoints.length;
        int windowSize = n - k;

        if(windowSize == 0){
            return totalPoints;
        }

        int maxPoints = 0;

        int strtIdx = 0;
        int endIdx = 0;

        while(endIdx < n){
            totalPoints -= cardPoints[endIdx];

            // System.out.println(maxPoints + " " + totalPoints);

            if((endIdx - strtIdx + 1) == windowSize){
                maxPoints = Math.max(maxPoints, totalPoints);

                totalPoints += cardPoints[strtIdx];
                strtIdx += 1;
            }

            endIdx += 1;
        }

        return maxPoints;
        */

        // Solution:

        // Dry Run:
        // [1, 2, 3, 4, 5, 6, 1]
        // k = 3
        // total => 6
        // 6 - 3 => 3 + 1 => 4
        // 4 - 2 + 6 => 8
        // 8 - 1 + 5 => 12

        int totalPoints = 0;

        int maxPoints = 0;
        
        // Maximum points from strt window;
        for(int i = 0; i < k; i++){
            totalPoints += cardPoints[i];
        }

        maxPoints = totalPoints;

        int n = cardPoints.length;
        int strt = k - 1;

        // Maximum points from both strt & end and end window;
        for(int i = n - 1; i >= (n - k); i--){
            // remove from strt;
            // round strt if checking from back;
            // strt = strt >= 0 ? strt : n + strt;
            totalPoints -= cardPoints[strt--];
            totalPoints += cardPoints[i];

            maxPoints = Math.max(maxPoints, totalPoints);

            // System.out.println(strt);
        }

        return maxPoints;
    }
}