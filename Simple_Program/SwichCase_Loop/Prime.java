public class Prime {
    public static void main(String[] args) {
        int n=30;
        boolean prime=n>1;
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
        }
        System.out.println(prime?"prime":"not prime");
    }
    }
    
}
