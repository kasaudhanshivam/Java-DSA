import java.util.*;


public class basics {
    public static void main(String[] args) {
        // System.out.println("Hello World");
        // int k = 4;
        // for(int i = 0; i < k; i++){
        //     for(int j = i; j >= 0; j--){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }


        Scanner sc = new Scanner(System.in);
        


        // float y = sc.nextFloat();
        // float z = sc.nextFloat();
        
        // // int avg = ((x+y+z)/3);
        // float sum = (x+y+z);
        
        // System.out.println("Average = " + sum);
        
        //  byte b = 4;
        //  char c = 'a';
        //  short s = 512;
        //  int $ = 1000;
        //  float f = 3.14f;
        //  double d = 99.9954;
        
        //  result = (f*b)+(i%c)-(d*s);
        
        // System.out.println($);
        
        // int x = 2, y = 5;
        // int exp1 = (x * y / x);
        // int exp2 = (x * (y / x));
        // System.out.print(exp1 + " , ");
        // System.out.print(exp2);
        
        
        // int x = 200, y = 50, z = 100;
        // if(x > y && y > z){
            //     System.out.println("Hello");
            // }
            // if(z > y && z < x){
                //     System.out.println("Java");
                // }
                // if((y+200) < x && (y+150) < z){
                    //     System.out.println("Hello Java");
                    // }
                    
                    
                    // int x, y, z;
                    // x = y = z = 2;
                    // x += y;
                    // y -= z;
                    // z /= (x + y);
                    // System.out.println(x + " " + y + " " + z);
                    
                    
                    // int x = 9, y = 12;
                    // int a = 2, b = 4, c = 6;
                    // int exp = 4/3 * (x + 34) + 9 * (a + b * c) + (3 + y * (2 + a)) / (a + b*y);
                    // System.out.println(exp);
                    
                    
                    
                    // int x = 10, y = 5;
                    // int exp1 = (y * (x / y + x / y));
                    // int exp2 = (y * x / y + y * x / y);
                    
                    // System.out.println(exp1);
                    // System.out.println(exp2);
                    
                    
                    
                    // if(x<500000){
                        //     System.out.println("Taxes you have to pay : " + 0 + " Rs");
                        // }else if (x>500000 && x<1000000) { 
        //     System.out.println("Taxes you have to pay : " + x*0.20 + " Rs");
        // }else{
            //     System.out.println("Taxes you have to pay : " + x*0.30 + " Rs");
            // }
            
            
            
            // System.out.println("Enter x : ");
            // int x = sc.nextInt();
        //     System.out.println("Choose operator in { +, -, *, /, %} : ");
        //     char op = sc.next().charAt(0);
            // System.out.println("Enter y : ");
            // int y = sc.nextInt();
        //     switch (op) {
        //         case '+':
        //         System.out.println("Result : " + (x+y));
        //         break;
        //     case '-':
        //         System.out.println("Result : " + (x-y));
        //         break;
        //     case '*':
        //         System.out.println("Result : " + (x*y));
        //         break;
        //     case '/':
        //         System.out.println("Result : " + (x/y));
        //         break;
        //     case '%':
        //         System.out.println("Result : " + (x%y));
        //         break;
        //     default:
        //         System.out.println("Wrong inputs !!");
        // }


        // System.out.println(((x<0)? "Negative": "Positive"));
        
        // double temp = 103.5;
        // System.out.println(((temp>100)? "You have fever.": "You dont have fever."));


        // sc.close();


        // int year = 2000;

        // if (year % 4 == 0 && year % 100 != 0) {
        //     System.out.println("Leap year.");
        // }
        // else if(year % 100 == 0 && year % 400 == 0){
        //     System.out.println("Leap year.");
        // }else{
        //     System.out.println("Not a leap year.");
        // }


        // int n = 10;
        // int d;
        // int rev = 0;

        // while (n>0) {
        //     d = n%10;
        //     rev = d + rev*10;
        //     n = n/10;
        // }


        // System.out.println(rev);



        // int n = 4;
        
        
        // if (n == 2) {
        //     System.out.println("Prime number.");
        // }else{
        //     boolean isPrime = true;
        //     for(int i = 2; i <= Math.sqrt(n); i++){
        //         if(n % i == 0){
        //         isPrime = false;
        //         }
        //     }
        //     if (isPrime == true) {
        //         System.out.println("Prime number.");
        //     }else{
        //         System.out.println("Not prime.");
        //     }
        // }


        // for(int i = 0; i<5 ; i++) {
        //     System.out.println("Hello");
        //     i+=2;
        // }



        // int n =5;
        // int oddSum = 0;
        // int evenSum = 0;

        // for(int i = 2; i < n; i++){
        //     if (i % 2 == 0) {
        //         evenSum += i;
        //     }else{
        //         oddSum += i;
        //     }
        // }


        // System.out.println("Even Sum : " + evenSum);
        // System.out.println("Odd Sum : " + oddSum);




        // int fac = 1;
        // for(int i = 1; i <= n; i++){
        //     fac *= i;
        // }
        // System.out.println(fac);


        System.out.println("Enter number: ");
        int n = sc.nextInt();

        for(int i = 1; i <= 10; i++){
            System.out.println(n + " * " + i + " = " + n*i);
        }





    }

}