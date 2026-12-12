//URL : https://www.geeksforgeeks.org/problems/prime-number2314/1
public class CheckPrimeNumber {
public static void main(String[] args) {

System.out.println(isPrime(7));       
System.out.println(isPrime(25));      

  
}

    
    static boolean isPrime(int n) {

        if (n <= 1) {
            return false;
        }
        int count = 0;

        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
        return count==2;
    }}