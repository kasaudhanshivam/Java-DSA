public class pattern {
    public static void print(){
        System.out.println("Helloo shivam");
    }
    
    public static int fac(int n){
        int fac = 1;
        for (int i = 1; i<= n ;i++) {
            fac *= i;
        }
        return fac;
    }

    public static int binomialCoff(int n , int r){
        int nCr = (fac(n)/(fac(r)*fac(n-r)));
        return nCr;
    }

    //Function overloading - number of parameters
    // public static int sum(int a, int b){
    //     return a+b;
    // }
    // public static int sum(int a, int b, int c){
    //     return a+b+c; 
    // }
    


    //Function overloading - number of datatypes
    public static int sum(int a, int b){
        return a+b;
    }
    public static float sum(float a, float b){
        return a+b;
    }



    public static boolean isPrime(int n){
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if(n%i==0){
                return  false;
            }
        }
        return true;
    }



    public static void printPrime(int n){
        for (int i = 2; i <= n; i++) {
            if(isPrime(i)){
                System.out.println(i);   
            }
        }
    }


    public static double binaryToDecimal(int n){
        int dig;
        int i = 0;
        double dec = 0;
        while(n > 0 ){
            dig = n%10;
            dec += (dig * Math.pow(2, i));
            n=n/10;
            i++;
        }
        return dec;
    }



    public static double decimalToBinary(int n){
        int bin = 0;
        int rem;
        int i = 0;
        while(n > 0 ){
            rem = n%2;
            bin = bin + (rem * (int)(Math.pow(10, i))) ;
            n=n/2;
            i++;
        }
        return bin;
    }




    public static boolean isPalindrome(int n){
        int num = n;
        int dig;
        int rev = 0;
        // int i = 0;
        while (num!=0) { 
            dig = num%10;
            rev = dig + (rev * 10);
            num=num/10;
        }

        if(n == rev){
            return true;
        }

    return false;
    }



    public static int digitSum(int n){
        int dig; 
        int sum = 0;
        while(n>0){
            dig = n%10;
            sum += dig;
            n/=10;
        }
        return sum;
    }





    public static void main(String[] args) {
        // // System.out.println("Print");
        // int n = 5;
        // // char ch = 'A';
        // for(int i = 0; i<n;i++){
        //     for (int j = n-i;j>=1;--j) {
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }

        // print();
        
        // System.out.println(fac(n));
        
        // System.out.println(binomialCoff(5, 2));

        // System.out.println(sum(1, 2, 3));
        // System.out.println(sum(1, 2));
        // System.out.println(sum(12.3f, 12.3f));


        // System.out.println(isPrime(6));

        // printPrime(10);


        // System.out.println(binaryToDecimal(101));
        // System.out.println(decimalToBinary(5));


        // System.out.println(isPalindrome(123));


        // System.out.println(digitSum(127));

    }
}