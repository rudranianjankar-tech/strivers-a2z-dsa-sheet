//URL: https://www.naukri.com/code360/problems/armstrong-number_1462443

public class ArmstrongNumber02 {
   public static void main(String[] args) {
    System.out.println(isArmstrong(1546));
    System.out.println(isArmstrong(153));
   }
   
   static boolean isArmstrong(int num){
     int original = num;
     int count = String.valueOf(num).length();
     int sum = 0;

     while(num!=0){
      int digit = num%10;
      
      int power = 1;

      for(int i=1;i<=count;i++){
        power = power*digit;
      }

      sum = sum + power;
      num=num/10;
     }
     return sum==original;
    

   }
    
}