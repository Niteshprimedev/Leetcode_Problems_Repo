class Solution {
    private boolean isNumber(char curr){
        return curr >= '0' && curr <= '9';
    }

    public int secondHighest(String s) {
        int secondLargestDigit = -1;

        int[] numArr = new int[10];

        Arrays.fill(numArr, -1);

        for(char curr : s.toCharArray()){
            if(isNumber(curr)){
                int numValue = curr - '0';
                numArr[numValue] = numValue;
            }
        }

        numArr = Arrays.stream(numArr)
             .boxed()
             .sorted(Collections.reverseOrder())
             .mapToInt(Integer::intValue)
             .toArray();
             
        boolean isFirstFound = false;

        for(int i = 0; i < 10; i++){
            // System.out.println(numArr[i]);
            if(numArr[i] != -1 && isFirstFound){
                secondLargestDigit = numArr[i];
                break;
            }
            else if(numArr[i] != -1){
                isFirstFound = true;
            }
        }

        return secondLargestDigit;
    }
}