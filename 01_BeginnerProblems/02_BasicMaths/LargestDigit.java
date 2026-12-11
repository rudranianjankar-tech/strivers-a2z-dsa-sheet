public class LargestDigit{

   public static int largest(int n){
    int max = 0;
    
    while(n>0){
        int digit = n%10;
        if(digit>max){
            max=digit;
        }
        n=n/10;
    }
    return max;

   }




}
    