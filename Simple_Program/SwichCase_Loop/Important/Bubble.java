package Important;
import java.util.Scanner;
public class Bubble {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("Enter n");
        n=sc.nextInt();
        int[]arr=new int[n];
        System.out.println("Elements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

            for(int i=0;i<n;i++){
                for(int j=0;j<n-1;j++){
                    for(int j=0;j<n-1-i;j++){
                    if(arr[j]>arr[j+1]){
                        int temp=arr[j];
                        arr[j]=arr[j+1];
                        arr[j+1]=temp;
                    }
                }
            }
            System.out.println("sorted arr");
                
            }
            for(int i=0;i<n;i++){

            sc.close();
        }
    }
}




