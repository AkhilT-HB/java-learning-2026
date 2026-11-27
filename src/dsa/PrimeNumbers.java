package dsa;

public class PrimeNumbers {

    public static void main(String[] args) {
        int num = 11;

        //prime number will only have two factors, 1 and itself, so if the count of factors is 2 it is prime.
        System.out.println("The number is prime?: " + isPrime(num));

    }

    static int countFactors(int p){

        int counter = 0;

        for(int i=1;i<=p;i++){
            if(p%i == 0){
                counter++;
            }
        }

        return counter;
    }

    static boolean isPrime(int n){
        if(n==1){
            return false;
        }
        if(countFactors(n) == 2){
            return true;
        }

        return false;
    }
}
