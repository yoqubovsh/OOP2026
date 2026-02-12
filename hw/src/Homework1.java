//public double shippingCalculator(int items) {
//TODO Write your code here for problem 1

public class Homework1 {

    public double shippingCalculator(int items){
        if (items<=0){
        return 0.0; }
    double FirstItem = 10.95;

    if (items > 1) {
        FirstItem = FirstItem + (items - 1) * 2.95;
    }
    return 0;
    }




    public boolean isValidTriangle(double a, double b, double c){
        //TODO Write your code here for problem 2

        if (a <= 0 || b <= 0 || c <= 0) {
          return false ;
        }

        else {
        return (a < b + c) && (b < a + c) && (c < a + b);
    }

    }




    public boolean isPrime(int n) {
        //TODO Write your code here for problem 3
        if (n <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }



    public  int hex2int(String hex) {
        if (hex == null || hex.length() != 1) {
            return -1;
        }

        char ch = hex.charAt(0);

        if (ch >= '0' && ch <= '9') {
            return ch - '0';
        }

        ch = Character.toUpperCase(ch);

        if (ch >= 'A' && ch <= 'F') {
            return ch - 'A' + 10;
        }

        return -1;
    }
    public String int2hex(int num) {
        //TODO Write your code here for problem 4
        if (num >= 0 && num <= 9) {
            return String.valueOf((char) ('0' + num));
        }

        if (num >= 10 && num <= 15) {
            return String.valueOf((char) ('A' + (num - 10)));
        }


        return "-1";
    }


}