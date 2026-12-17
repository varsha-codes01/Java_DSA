package JavaBasics;
import java.util.*;

public class Patterns {

    public static void hollowRectangle(int n){
        System.out.println();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n+1; j++){
                if(i==1 || j==1 || i==n || j==n+1){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void invertedAndRotatedHalfPyramid(int n){
        System.out.println();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int k=1; k<=i; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void invertedHalfPyramidWithNumbers(int n){
        System.out.println();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i+1; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void floydsTriangle(int n){
        System.out.println();
        int num = 1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void binaryHalfPyramid(int n){
        System.out.println();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                if((i+j) % 2 == 0){
                    System.out.print(1 + " ");
                }
                else{
                    System.out.print(0 + " ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void butterfly(int n){
        System.out.println();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            for(int k=1; k<=2*(n-i); k++){
                System.out.print("  ");
            }
            for(int t=1; t<=i; t++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int i=n; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            for(int k=1; k<=2*(n-i); k++){
                System.out.print("  ");
            }
            for(int t=1; t<=i; t++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void rhombus(int n){
        System.out.println();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int k=1; k<=n; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void hollowRhombus(int n){
        System.out.println();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int k=1; k<=n; k++){
                if(i==1 || k==1 || i==n || k==n){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void diamond(int n){
        System.out.println();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int k=1; k<=2*i-1; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int i=n; i>=1; i--){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int k=1; k<=2*i-1; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter n: ");
        int n = sc.nextInt();

        hollowRectangle(n);
        invertedAndRotatedHalfPyramid(n);
        invertedHalfPyramidWithNumbers(n);
        floydsTriangle(n);
        binaryHalfPyramid(n);
        butterfly(n);
        rhombus(n);
        hollowRhombus(n);
        diamond(n);

        sc.close();
    }
    
}
