
class Solution {

    private boolean isDigit(char curr) {
        return curr >= '0' && curr <= '9';
    }

    private char getChar(char curr, int digit) {
        return (char) (curr + digit);
    }

    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);

            if (isDigit(curr)) {
                int digit = curr - '0';
                sb.append(getChar(s.charAt(i - 1), digit));
            } else {
                sb.append(curr);
            }
        }

        return sb.toString();
    }
}