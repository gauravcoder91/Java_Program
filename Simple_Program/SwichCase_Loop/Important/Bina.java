package Important;
import java.util.Scanner;
public class Bina {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[]a=new int[5];
        int key;
    
        System.out.print("Enter 5 number");

        for(int i=0;i<a.length;i++){
        a[i]=sc.nextInt();
        }

        for (int i=0; i<a.length; i++) {

        
        System.out.print("Enter find key");
        key=sc.nextInt();

        int low=0,high=a.length-1;
        int found=-1;


        while(low<=high){
            int mid=(low+high)/2;

        
                
            
         if([mid]==key){
                found=mid;
                break;
            } else if(a[mid]<key){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        System.out.println(found==-1?"not found":"found at index"+found);
    }
}
}

