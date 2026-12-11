class Solution {
    public int majorityElement(int[] nums) {
        // Meta Prep Time Practice
        // Solution 1: Moore's Algo

        int majorityElFreqNum = nums.length / 2;

        int majorityEl = -1;
        int majorityElFreq = 0;

        for(int num : nums){
            if(majorityElFreq == 0){
                majorityEl = num;
            }

            if(num == majorityEl){
                majorityElFreq += 1;
            }
            else{
                majorityElFreq -= 1;
            }
        }
        
        // when the majority element doesn't exist;
        majorityElFreq = 0;
        for(int num : nums){
            if(num == majorityEl){
                majorityElFreq += 1;
            }
        }

        if(majorityElFreq > majorityElFreqNum) return majorityEl;
        
        return -1;
    }
}