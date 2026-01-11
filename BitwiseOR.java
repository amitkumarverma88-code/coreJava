package ProblemStatement;

public class BitwiseOR {
    public static void main(String[] args) {


        int key = 42;
        String secret = "Hi";  // ASCII
        for(char c : secret.toCharArray()) {
            System.out.print((char)(c ^ key));  // Encrypted chars
        }
// Same XOR with key = decrypt!

        for(int i=1; i<=100; i++) {
            if(i%15==0) System.out.println("FizzBuzz");
            else if(i%3==0) System.out.println("Fizz");
            else if(i%5==0) System.out.println("Buzz");
            else System.out.println(i);
        }


    }

}
