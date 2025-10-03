public class Fibonacci {

    public static void main(String[] args) {
        int number = 10;
        // Uses the convention of fibonacci where its 1,1,2,3,5; such that 1 is repeated
        System.out.println("The " + number + "th term of the fibonacci sequence is " + fibonacci(number));

    }

    /**
     * Returns an integer that is the nth Fibonacci number
     * @param n the nth desired Fibonacci Number
     * @return Desired Fibonacci Number
     */
    public static int fibonacci(int n) {
        int currentNum = 0;
        //Base Cases
        if (n <= 0){
            return 0;
        }
        else if (n == 1){
            return 1;
        }

        else{
            currentNum = fibonacci(n-1) + fibonacci(n-2);
            return currentNum;
        }
    }
}
