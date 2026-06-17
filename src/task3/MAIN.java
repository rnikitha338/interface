package task3;




interface NumberChecker {
    boolean checkNumber(int number);
}

interface CharChecker {
    void checkChar(char ch);
}

public class MAIN {

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        
        NumberChecker numChecker = new NumberChecker() {
            @Override
            public boolean checkNumber(int number) {
                return isPrime(number);
            }
        };

        CharChecker charChecker = new CharChecker() {
            @Override
            public void checkChar(char ch) {
                int asciiValue = (int) ch;
                if (isPrime(asciiValue)) {
                    System.out.println("The ASCII value of '" + ch + "' (" + asciiValue + ") is prime.");
                } else {
                    System.out.println("The ASCII value of '" + ch + "' (" + asciiValue + ") is not prime.");
                }
            }
        };

        int sampleNumber = 7;
        boolean isNumPrime = numChecker.checkNumber(sampleNumber);
        System.out.println("Is " + sampleNumber + " prime? " + isNumPrime);

        char sampleChar = 'A';
        charChecker.checkChar(sampleChar);
    }
}
