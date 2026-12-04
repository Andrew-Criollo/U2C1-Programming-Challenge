public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        //implement code here
        String result = "";
        for (int i = 0; i < str.length(); i+=2) {
            String current = str.substring(i,i+1);
            if (!current.equals(" ")){
                result += current;
            }

        }
            
        return result;
    }

    public int halvingSteps(int num) {
        int num2 = num;
        int sum = 0;
        while (num2 > 1) {
            num2 = num2/2;
            sum+=1;
        }
        return sum;
    }

    public double factorial(int num) {
        //implement code here
        double result = 1;
        for (int i = 1; i <= num; i++) {
            result *= i;   
        }
        return result;
    }

    public String rightTriangle(int rows, String symbol) {
        String result = "";
        for (int i = 1; i <= rows; i++) {
            int count = 0;
            while (count < i) {
                result += symbol;
                count++;
            }
            result += "\n";
        }
        return result;
    }

}
