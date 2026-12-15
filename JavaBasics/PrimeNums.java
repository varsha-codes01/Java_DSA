package JavaBasics;
import java.util.Scanner;

public class  PrimeNums{

    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        } 
        for (int i = 2; i<=n/i; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void primeInRange(int r){
        if(r < 2){
            System.out.println("No primes in this range!");
            return;
        }else 
            System.out.println("All prime numbers between 1 and " + r + ": ");
        
        for(int i=2; i<=r; i++){
            if(isPrime(i)){
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter range: ");
        int r = sc.nextInt();
        primeInRange(r);


        sc.close();
    }
}