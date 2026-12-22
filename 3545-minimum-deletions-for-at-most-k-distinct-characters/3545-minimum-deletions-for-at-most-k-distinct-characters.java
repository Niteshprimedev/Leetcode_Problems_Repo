class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> freqMap = new HashMap<>();
        int minNumOfDels = 0;

        for(char curr : s.toCharArray()){
            freqMap.put(curr, freqMap.getOrDefault(curr, 0) + 1);
        }

        if(freqMap.size() == k){
            return minNumOfDels;
        }

        ArrayList<Integer> freqSortedArr = new ArrayList<>();

        for(Map.Entry<Character, Integer> entry : freqMap.entrySet()){
            int hashValue = entry.getValue();
            freqSortedArr.add(hashValue);
        }

        Collections.sort(freqSortedArr);
        int noOfCharsToBeDeleted = freqSortedArr.size() - k;

        for(int idxI = 0; idxI < noOfCharsToBeDeleted; idxI++){
            minNumOfDels += freqSortedArr.get(idxI);
        }
        
        return minNumOfDels;
    }
}