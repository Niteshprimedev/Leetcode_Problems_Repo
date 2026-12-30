class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> strFreqMap = new HashMap<>();
        String kthDistStrFromArr = "";

        for(String currStr : arr){
            strFreqMap.put(currStr, strFreqMap.getOrDefault(currStr, 0) + 1);
        }

        for(String currStr : arr){
            int strFreq = strFreqMap.get(currStr);

            if(strFreq == 1){
                k -= 1;
            }

            if(k == 0){
                kthDistStrFromArr = currStr;
                break;
            }
        }

        return kthDistStrFromArr;
    }
}