package JavaBasics;
import java.util.*;

public class NumberSystem {

    public static int binToDec(int b){
        int dec = 0;
        int power = 0;
        while (b > 0) {
            int lastDigit = b % 10;
            dec += lastDigit * (int)Math.pow(2, power);
            power++;
            b /= 10;
        }
        return dec;
    }

    public static int decToBin(int d){
        int bin = 0;
        int power = 0;
        while(d > 0){
            int rem = d % 2;
            bin += rem * (int)Math.pow(10, power);
            d /= 2;
            power++;
        }
        return bin;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(binToDec(1101)); // 13
        System.out.println(decToBin(13)); // 1101

        sc.close();
    }
}
