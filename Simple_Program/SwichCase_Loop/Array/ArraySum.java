package Array;

public class ArraySum {
    public static void main(String[] args){
        int[]a={7,8,9,6,5};
        int sum=0;

        for(int i=0;i<a.length;i++){
            sum=sum+a[i];
        }
        System.out.println("sum="+sum);

    }
    
}
