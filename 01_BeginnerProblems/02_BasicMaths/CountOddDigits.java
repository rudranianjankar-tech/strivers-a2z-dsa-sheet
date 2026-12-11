public class CountOddDigits{
    
    static int countOdd(int n){

        int count = 0;

        while(n>0){

            if(n%2!=0){
                count++;
                
            }
            n = n / 10;

        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countOdd(24567893));
    }
}