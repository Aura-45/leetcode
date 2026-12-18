class Solution {
    public String removeKdigits(String num, int k) {

        StringBuilder stack = new StringBuilder();

        for (char digit : num.toCharArray()) {

            // Remove larger previous digits
            while (stack.length() > 0 && k > 0 &&
                   stack.charAt(stack.length() - 1) > digit) {

                stack.deleteCharAt(stack.length() - 1);
                k--;
            }

            stack.append(digit);
        }

        // If k digits are still remaining
        while (k > 0 && stack.length() > 0) {
            stack.deleteCharAt(stack.length() - 1);
            k--;
        }

        // Remove leading zeros
        int index = 0;

        while (index < stack.length() && stack.charAt(index) == '0') {
            index++;
        }

        String result = stack.substring(index);

        return result.isEmpty() ? "0" : result;
    }
}