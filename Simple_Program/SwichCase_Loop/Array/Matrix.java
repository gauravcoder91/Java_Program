package Array;
import java.util.Scanner;
public class Matrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[][]a=new int[3][3];

    
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
            System.out.print("Enter Number" + " ");
            a[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
            System.out.print(a[i][j]+ " ");
            }
            System.out.println();
        }
    sc.close();
}
}
