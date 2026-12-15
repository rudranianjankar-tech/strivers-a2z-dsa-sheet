public class Patterns {

    public static void main(String[] args) {

        pattern1(5);
        pattern2(5);
        pattern3(5);
        pattern4(5);
        pattern5(5);
        pattern6(5);
        pattern7(5);
        pattern8(5);
        pattern9(5);
        pattern10(5);
        pattern11(5);
        pattern12(5);
        pattern13(5);
        pattern14(5);
        pattern15(5);
        pattern16(5);
        pattern17(5);
        
        
        /*
        
        
        pattern16(5);
        pattern17(5);
        pattern18(5);
        pattern19(5);
        pattern20(5);
        pattern21(5);
        pattern22(5);*/
    }

    // pattern 1
    static void pattern1(int n){
       for(int i=1;i<=n;i++){

         for(int j=1;j<=n;j++){

            System.out.print("*");
            }
            System.out.println();
       }
    }

    // pattern 2
    static void pattern2(int n){
        for(int i=1; i<=n; i++){

            for(int j=1; j<=i; j++){

            System.out.print("*");
            }
            System.out.println();
        }
    }

    // pattern 3
    static void pattern3(int n){
        for(int i=1; i<=n; i++){

            for(int j=1; j<=i; j++){

            System.out.print(j);
            }
            System.out.println();
        }
    }

    // pattern 4
    static void pattern4(int n){
        for(int i=1; i<=n; i++){

            for(int j=1; j<=i; j++){

            System.out.print(i);
            }
            System.out.println();
        }
    }

    // pattern 5
    static void pattern5(int n){
        for(int i=1; i<=n; i++){

            for(int j=1; j<=n-i+1; j++){

                System.out.print("*");
            }
            System.out.println();
        }
    }

    // pattern 6
    static void pattern6(int n){
        for(int i=1; i<=n; i++){

            for(int j=1; j<=n-i+1; j++){

                System.out.print(j);
            }
            System.out.println();
        }
    }

    // pattern7
    static void pattern7(int n){
        for(int i=1; i<=n; i++){

            for(int j=1; j<=n-i; j++){

                System.out.print(" ");

            }
            for(int j=1; j<=2*i-1; j++){

                System.out.print("*");
            }
            System.out.println();
        }
    }

    // pattern8
    static void pattern8(int n){
        for(int i=1; i<=n; i++){

            for(int j=1; j<=i-1; j++){

                System.out.print(" ");

            }
            for(int j=1; j<=2*(n-i)+1; j++){

                System.out.print("*");
                
            }
            System.out.println();
        }
    }

    // pattern9
    static void pattern9(int n){
        for(int i=1; i<=n; i++){

            for(int j=1; j<=n-i; j++){

                System.out.print(" ");

            }
            for(int j=1; j<=2*i-1; j++){

                System.out.print("*");
            }
            System.out.println();
        }
    
        for(int i=1; i<=n; i++){

            for(int j=1; j<=i-1; j++){

                System.out.print(" ");

            }
            for(int j=1; j<=2*(n-i)+1; j++){

                System.out.print("*");
                
            }
            System.out.println();
        }
    }

    // pattern10
    static void pattern10(int n){
        for(int i=1; i<=n; i++){

            for(int j=1; j<=i; j++){

                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n; i>=1 ; i--){

            for(int j=1;j<=i;j++){

                System.out.print("*");
            }
            System.out.println();
        }
        
    }

    // pattern11
    static void pattern11(int n){
        for(int i=1;i<=n;i++){

            for(int j=1;j<=i;j++){
                
                if((i+j)%2==0){
                    System.out.print("1 ");
                }else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }

    // pattern12
    static void pattern12(int n){
        for(int i=1;i<=n;i++){

            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            for(int j = 1; j <= 2 * (n - i); j++) {
            System.out.print(" ");
            }
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }
            System.out.println();


        }
    }

    // pattern13

    static void pattern13(int n) {

    int num = 1;

    for (int i = 1; i <= n; i++) {

        for (int j = 1; j <= i; j++) {

            System.out.print(num + " ");
            num++;
        }

        System.out.println();
    }
}
// pattern14

    static void pattern14(int n) {
    for (int i = 1; i <= n; i++) {

        for (int j = 1; j <= i; j++) {

            System.out.print((char)('A'+j-1));
           
        }

        System.out.println();
    }
}
// pattern15

    static void pattern15(int n) {
    for (int i = n; i>= 1; i--) {

        for (int j = 1; j <= i; j++) {

            System.out.print((char)('A'+j-1));
           
        }

        System.out.println();
    }
}
// pattern15

    static void pattern16(int n) {
    for (int i = 1; i<=n; i++) {

        for (int j = 1; j <= i; j++) {

            System.out.print((char)('A'+i-1));
           
        }

        System.out.println();
    }
}





}