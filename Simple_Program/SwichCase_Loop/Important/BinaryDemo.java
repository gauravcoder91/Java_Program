package Important;

public class BinaryDemo {
    public static void main(String[] args){
        int[]a={10,20,30,40,50,60,70};
        int key=40;
        int low=0,high=a.length-1;
        int found=-1;

        while(low<=high){
            int mid=(low+high)/2;

            if(a[mid]==key){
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
