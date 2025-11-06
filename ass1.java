// public class ass1 {
//     public static void main(String[] agrgs){
//         System.out.println("helo ji ");
//     }
// }
import java.util.*;

public class ass1 {
    public static void main(String[] args){
        // Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int sum = a + b;
        // System.out.println(sum);

        // Scanner sc = new Scanner(System.in);
        // String name = sc.nextLine();
        // System.out.println(name);

        // Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int product = a * b;
        // System.out.println(product);

        // int age = 29;
        // if(age <= 18){
        //     System.out.println("minor");
        // }else{
        //     System.out.println("adult");
        // }

        // int a = 12;
        // int b = 69;
        // if(a>b){
        //     System.out.println("a is largest of 2");
        // }else{
        //     System.out.println("b is largest of 2");
        // }

        // int num =235;
        // if(num % 2 == 0){
        //     System.out.println("even no.");
        // }else{
        //     System.out.println("odd no.");
        // }

        // int age = 14;
        // if(age >= 18){
        //     System.out.println("beta bda ho gya hai ");
        // }else if(age >= 13){
        //     System.out.println("oho bcha bda ho rha hai");
        // }else{
        //     System.out.println("tumse na ho payega");
        // }

        // Income Tax Calculator
        // Scanner sc = new Scanner(System.in);
        // int income = sc.nextInt();
        // int tax;
        // if(income < 500000){
        //      tax = 0;
        // }else if(income < 1000000){
        //     tax = (int)(income*0.2);
        // }else{
        //     tax = (int)(income*0.3);
        // }
        // System.out.println("youe tax is " + tax);

        // int a = 200;
        // int b = 230;
        // int c = 35;

        // if(a > b && a > c){
        //     System.out.println("a is largest of 3");
        // }else if(b > c){
        //     System.out.println("b is largest of 3");
        // }else{
        //     System.out.println("c is largest of 3");
        // }

    //    int number = 4;
    //    String type = (number % 2) == 0 ? "even" :"odd";
    //    System.out.println(type);

    // // 1.Even or Odd:
    // int a = 21;
    // if(a % 2 == 0){
    //     System.out.println("even no.");
    // }else{
    //     System.out.println("odd no.");
    // }


    // // 2.Positive, Negative or Zero:
    // int a = 0;
    // if(a == 0){
    //     System.out.println("a is zero");
    // }else if(a > 0){
    //     System.out.println("a is positive no.");
    // }else{
    //     System.out.println("a is nagative no.");
    // }


    // 3.Greatest of Two Numbers:
    // int a = 34;
    // int b = 5;
    // if(a > b){
    //     System.out.println(" a is greter of 2");
    // }else{
    //     System.out.println("b is greater of 2");
    // }


    // // 4.Leap Year Check:
    // int year = 2024;
    // if(year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)){
    //     System.out.println("leap year");
    // }else{
    //     System.out.println("not a leap year");
    // }


    // // 5.Eligible for Voting:
    // int age = 20;
    // if(age < 18){
    //     System.out.println("not Eligibal for vote");
    // }else{
    //     System.out.println("Eligible for vote");
    // }
    

    // // 6.Max of Three Numbers:
    // int a = 23;
    // int b = 46;
    // int c = 340;
    // if(a > b && a > c){
    //     System.out.println(" a is largest of 3");
    // }else if(b > c){
    //     System.out.println("b is largest of 3");
    // }else{
    //     System.out.println("c is largest of 3");
    // }


    // // 7.Character Check:
    // Scanner sc = new Scanner(System.in);
    // System.out.println("bhai ab bta kiska puchna hai");
    // char c = sc.next().charAt(0);
    // if(c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z'){
    //     if(c == 'a' || c == 'A' || c == 'e' || c == 'E' || c == 'i' || c == 'I' || c == 'o' || c == 'O' || c == 'u' || c == 'U' ){
    //         System.out.println("bhai aapne jo char. likha hai wo vowel hai");
    //     }else{
    //         System.out.println("char is consonent");
    //     }
    // }else if(c >= '0' && c <= '9'){
    //     System.out.println("bhai tune jo likha hai na wo digit hai");
    // }else{
    //     System.out.println("bhai tune jo liha hai wo specific character hai");
    // }

    // // 8.Calculator Program:
    // Scanner sc = new Scanner(System.in);
    // System.out.println("bhai first no. daal");
    // int a = sc.nextInt();
    // System.out.println("bhai 2nd no. dal");
    // int b = sc.nextInt();
    // System.out.println("bhai operetor daal");
    // char op = sc.next().charAt(0);
    // if(op == '+'){
    //     System.out.println("a + b => " +  (a+b));
    // }else if(op == '-'){
    //     System.out.println("a - b => " + (a-b));
    // }else if (op == '*'){
    //     System.out.println("a * b => " + (a*b));
    // }else if(op == '/'){
    //     System.out.println("a / b => " + (a/b));
    // }else if( op == '%'){
    //     System.out.println("a % b => " + (a%b));
    // }else{
    //     System.out.println("bhai opretor shi daal tere pass bas +,-,*,/,% ka option hai");
    // }

    // // 9.Grade Calculator:
    // Scanner sc = new Scanner(System.in);
    // System.out.println("bhai apne marks bta 0 to 100");
    // int marks = sc.nextInt();
    // if(marks >= 90){
    //     System.out.println("grade A");
    // }else if(marks >= 80){
    //     System.out.println("grade B");
    // }else if(marks >= 70){
    //     System.out.println("grade C");
    // }else if(marks >= 60){
    //     System.out.println("grade D");
    // }else{
    //     System.out.println("failed");
    // }
    

    // // // 10.Even Sum of Digits:
    // Scanner sc = new Scanner(System.in);
    // System.out.println("le bhai dal number 3 digit ka");
    // int digit = sc.nextInt();
    // if(digit < 100 || digit > 999){
    //     System.out.println("bhai 3 digit ka no. dalna hai");
    // }else{
    //     int d1 = digit % 10;
    //     int d2 = (digit/10) % 10;
    //     int d3 = (digit/100) % 10;
        
    //     int sum = d1 + d2 + d3;

    //     if(sum % 2 == 0){
    //         System.out.println("sum is even ");
    //     }else{
    //         System.out.println("sum is odd no.");
    //     }
    // }


    // // 11.Smallest of Fou numbers:
    // int  a = 1;
    // int b = 200;
    // int c = 20;
    // int d = 3;
    // if(a < b && a < c && a < d){
    //     System.out.println("a is smallest  of 4");
    // }else if(b < c && b <d){
    //     System.out.println("b is smallest of 4");
    // }else if(c < d){
    //     System.out.println("c is smallest of 4");
    // }else{
    //     System.out.println("d is smallest of 4");
    // }

    // 12.Number in Range Check:
    // int num = 100;
    // String range = num <= 100 && num >= 10 ? "range me hai" : "range me nhi hai";
    // System.out.println(range);

    // // 13.Quadrant Finder:
    // Scanner sc = new Scanner(System.in);
    // System.out.println("bhai x ki value bta to");
    // int x = sc.nextInt();
    // System.out.println("bhai y ki value bta to");
    // int y = sc.nextInt();
    // if(x>0 && y >0){
    //     System.out.println("1st me");
    // }else if(x<0 && y > 0){
    //     System.out.println("2nd me");
    // }else if(x<0 && y <0){
    //     System.out.println("3rd me ");
    // }else if(x >0 && y <0){
    //     System.out.println("4th me");
    // }else{
    //     System.out.println("origin par mtlb (0,0) par");
    // }

    // // 14.Electricity Bill Calculator:
    //  int unit = 234;
    //  double bill = 0;

    //  if(unit <= 0){
    //     System.out.println("bhai unit to shi daal le");
    //  }else if(unit <= 100){
    //     bill = unit * 5;
    //  }else if(unit <= 200){
    //     bill = (100 * 5) + ((unit - 100)*7);
    //  }else{
    //     bill = (100*5) + (100*7)  + ((unit - 200)*10);
    //  }

    //  double surcharge = bill * 0.05;
    //  double total = bill + surcharge;
    //  System.out.println("Total Bill: ₹" + total);



    // 15Absolute Difference:
    // Do numbers input lo, unka difference nikalo bina Math.abs() use kiye (ternary operator se).

    Scanner sc = new Scanner(System.in);
    System.out.println("bhai phle no. de de ");
    int a = sc.nextInt();
    System.out.println("bhai dusra no. daal");
    int b = sc.nextInt();

    int diff = (a > b) ? a-b : b-a;
    System.out.println(diff);











    }
}
