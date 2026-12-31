public class basicMaths {

////problem solving in basicMaths...
////    problem 1
////    # Print digit as it is for example--53127
//public static void printDigits(int num) {
////  agr mera num =0 ha to main ruk jau ga
////   agr mera num !=0 ha to main processing krta rahuga
//    while(num!=0){
//        int digit = num%10;
//        System.out.println(digit);
////        last digit remove
//        num=num/10;
//    }
//}
//    public static void main(String[] args) {
//    int num =53127;
//    printDigits(num);
//}
//

    ////     problem 2
////    print count digit of a number
//public static int  countDigits(int num) {
//    int count = 0;
//    while(num!=0){
//        int digit = num%10;
//        count++;
//        num=num/10;
//    }
//    return count;
//}
//    public static void main(String[] args) {
//    int num =531274;
//    int ans =countDigits(num);
//    System.out.println(ans);
//
//    }

    /// /problem 3
    //sum of digits of a number
//    public static int  sumOfDigits(int num) {
//    int sum = 0;
//    while(num!=0){
//        int digit = num%10;
//       sum+=digit;
//        num=num/10;
//    }
//    return sum;
//}
//    public static void main(String[] args) {
//    int num =531274;
//    int ans =sumOfDigits(num);
//    System.out.println(ans);
//
//    }

    /// /problem 4
    //reverse a number

//    public static int  reverseANumber(int num) {
//   int sum=0;
//        while(num!=0){
//            int digit = num%10;
//            sum =sum*10+ digit ;
//            num=num/10;
//        }
//        return sum;
//    }
//    public static void main(String[] args) {
//        int num =531274;
//        int ans =reverseANumber(num);
//        System.out.println(ans);
//
//    }

    /// /problem 5
//    //Palindrome number
////    means if the number will be 1221 the it will be palindrome if i read it from right it is same
////    if i read it from left then also it will be same
//       public static boolean isPalindrome(int num) {
//
//           int reversedNumber = reverseANumber(num);
//           int originalNumber = num;
//           if (reversedNumber == originalNumber) {
//               System.out.println("The given number is a palindrome.");
//               return true;
//           } else {
//               System.out.println("The given number is not a palindrome.");
//               return false;
//           }
//       }
//
//    public static void main(String[] args) {
//       boolean ans=isPalindrome(1221);
//       System.out.println(ans);
//    }


    /// /problem 6
    //check whether the number is prime or not
//    public static boolean isPrimeOrNot(int num) {
//        for (int i=2;i*i<=num;i++) {
//            if (num%i==0) {
//                return false;
//            }
//        }
////        for (int i = 2; i < num; i++) {
////            if (num % i == 0) {
////                return false;
////            }
////        }
////        yaha tabhi pohch paoge, jb loop se bahar niklo ge
////        or loop se bahar tb niklo ge jb kabhi bhe reminder main zero na aaye
////         or agr kabhi zero ni aaya it means its a prime number return true
//        return true;
//    }
//    public static void main(String[] args) {
//      int num=23;
//        System.out.println(isPrimeOrNot(num));
//    }


    /// /problem 7
//    //GCD of a number greatest common divisor of a number or hcf
    static int getGCD(int a,int b){
        //gcd(a,b)=gcd(b,a%b);
        while(b!=0) {
            int oldValueOfb = b;
            b=a%b;
            a=oldValueOfb;
        }
        //jb mera b 0 hoga tb, a ki place pr gcd milega
        int ans=a;
        return ans;


    }
//
//    public static void main(String[] args) {
//        System.out.println( getGCD(18,12));
//    }

    /// /problem 8
    //LCM of a number
    static int getLcm(int a,int b){
        int GCD=getGCD(a,b);
        //gcd(18,12)=6;
        int product = a*b;
        //product(a,b)=216
        int lcm =product/GCD;
        //216/6
        return lcm;
    }

    public static void main(String[] args) {
        System.out.println(getLcm(18,12));
    }
    /// /problem 9
    //Armstrong number are the number that is equal to sum of power of its digit
    //abc=Acube+Bcube+Ccube


}
