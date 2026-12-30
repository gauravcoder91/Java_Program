
import java.util.Scanner;
public class GradeMarks {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int marks;

        System.out.print("Enter Marks");
        marks=sc.nextInt();

        if(marks<0||marks>100)
        {
            System.out.println("Invailed Marks");
        }
        else if(marks>90){
            System.out.println("Grade A+");
        }
        else if(marks>75){
            System.out.println("Grade A");
        }
        else if(marks>65){
            System.out.println("Grade B");
        }
        else if(marks>45){
            System.out.println("Grade C");
        }
        else{
            System.out.println("Fail");
        }
        sc.close();
    }
    
}
