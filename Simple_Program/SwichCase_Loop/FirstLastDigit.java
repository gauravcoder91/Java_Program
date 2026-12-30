public class FirstLastDigit {
    public static void main(String[] args) {
        int n=4567;
        int last=n%10;
        while(n>=10){
            n/=10;
            System.out.println("first="+n+",last="+last);
    }}
    
}
