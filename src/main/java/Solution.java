public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/
    public static void main(String[] args) {
    Solution s = new Solution();
    System.out.println(s.everyOtherChar("ab cd"));   // should print Cmue
    // System.out.println(s.halvingSteps(30));             // should print 4
    // System.out.print(s.rightTriangle(3, "*"));
    // System.out.print(s.factorial(5));          // should print a triangle
    }
    public Solution() {}

    public String everyOtherChar(String str) {
        String str2 = "";
        String str3 = "";
        for (int r = 0; r <= str.length()-1; r += 2){
            if (r == str.length()) {
                str2 = str2.concat(str.substring(r));    
                }else{
                str2 = str2.concat(str.substring(r, r+1));
                }
        }
        for(int t = 0; t <= str2.length()-1; t++){
            if (str2.charAt(t) != ' '){
                if (t == str.length()) {
                str3 = str3.concat(str2.substring(t));    
                }else{
                str3 = str3.concat(str2.substring(t, t+1));
                }
            }
        }
        return str3;
    }

    public int halvingSteps(int num) {
        int count = 0;
        while (num > 1){
            num /= 2;
            count++;
        }
        //implement code here
        return count;
    }

    public double factorial(int num) {
        int total = 1;
        if (num == 0){
            return 1;
        }
        for(int i = 1; i <= num; i++){
            total *= i;
        }
        //implement code here
        return total;
    }

    public String rightTriangle(int rows, String symbol) {
        //implement code here
        String solution = "";
        for(int i = 1; i <= rows; i++){
            for(int x = 0; x < i; x++ ){
                solution = solution.concat(symbol);
            }
            solution = solution.concat("\n");
        }
        return solution;
    }

}
