public class Main {
    public static void main(String[] args) {
        int a=20,b=10;

        //Assignment Operator
        int x=10;
        x+=5;
        System.out.println("x+=5:"+x);
        x-=3;
        System.out.println("x-=3:"+x);
          x*=2;
        System.out.println("x*=2:"+x);
        x/=4;
        System.out.println("x/=4:"+x);
          x%=3;
        System.out.println("x%=3:"+x);
        x-=3;
        System.out.println("x-=3:"+x);

        //Modulus op
        System.out.println("a%b="+(a%b));
        //Division op
        System.out.println("a/b="+(a/b));
        //Equal to op
        System.out.println("a==b:"+(a==b));
    }
    
}
