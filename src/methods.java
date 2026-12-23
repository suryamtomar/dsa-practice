public class methods {
//methods is an entity that enables us to reuse the block of code......
        //Basic Syntax:to write methods in java:-




//              returnType methodName(parameters){
                  //// return type means boolean,int ,string,or function doesn't
                  /// return any value then it is void function/.

                 ////method type like print name or print2katable or create user or method name
                 ///  should be meaning full and intuative/.
//                  method body
//                   }
//         1st example:for printing the table of 2;
//           static void print2Table(){
//               for(int i=1;i<=10;i++){
//                   int ans=2*i;
//                   System.out.println(" ->"+ans);
//
//               }
//
//           }
//           //here int a and int b are called paprameters
//           static void printsum(int a,int b){
//               System.out.println("sum-->"+(a+b));
//           }
//           //example of void functions
//           static void multiplication(int a,int b){
//               System.out.println("multiplication-->"+(a*b));
//           }
           //example of non void function
//            static int add(int a,int b){
//               return a+b;
//            }
            static int solve(int num){
                System.out.println("inside solve: "+num);
                 num=num*2;
                System.out.println("inside solve: "+num);

                return num;
            }
 //method signature means .....return type+methodtype(parameters);
    public static void main(String[] args) {
                int num=5;
        System.out.println("inside main: "+num);
            solve(num);
        System.out.println("inside main: "+num);
            }


//               int result=add(3,9);
//        System.out.println(result);


//        System.out.println("hii");
//        //here we give the value those value called arguments
//        printsum(9,8);
//        multiplication(4,5);
//        print2Table();
//        System.out.println("bunty");
    }









