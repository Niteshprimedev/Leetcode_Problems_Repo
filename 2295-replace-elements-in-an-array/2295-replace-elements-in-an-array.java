class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, List<Integer>> numsMap = new HashMap<>();

        for(int idx = 0; idx < nums.length; idx++){
            int num = nums[idx];
            numsMap.put(num, Arrays.asList(idx, num));
        }

        for(int[] currOps : operations){
            int opNum = currOps[0];
            int opReplaceNum = currOps[1];

            List<Integer> hashValue = numsMap.remove(opNum);
            hashValue.set(1, opReplaceNum);
            numsMap.put(opReplaceNum, hashValue);
        }

        int[] numsAfterOps = new int[nums.length];

        for(Map.Entry<Integer, List<Integer>> entry : numsMap.entrySet()){
            int mapKey = entry.getKey();
            List<Integer> hashValue = entry.getValue();

            int numIdx = hashValue.get(0);
            int numVal = hashValue.get(1);
                    
            numsAfterOps[numIdx] = numVal;
        }

        return numsAfterOps;
    }
}