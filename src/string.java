import java.util.Scanner;
////string is a sequence of multiple character's. when multiples character's
// combines to form a word that particular word is called a string.

    ////there are two ways to create a string ...
    /// first is
    /// String str="suryam";
    /// second is
    /// String str=new String("suryam");

public class string {
    public static void main(String[] args) {
//        String firstName="SURYAM";
//        String lastName=new String("TOMAR");
////        Basic operation in string:-
//        System.out.println(firstName+" "+lastName);
////        It compares both First and Last name:-
//        System.out.println(firstName.compareTo(lastName));
////        It is used for printing the length of string:-
//        System.out.println(firstName.length());
////        It is use for printing the single character of any  string:-
//        System.out.println(firstName.charAt(2));
//////       comparing strings:-
//                there are two-way's to compare strings in java :1
////                1 .equals()
//                String sr1="bunty";
//                String sr2=new String("bunty");
//                if (sr1.equals(sr2)){
//                    System.out.println("both strings are equal");
//                }else{
//                    System.out.println("both strings are not equal");
//                }
//
////                2 .equalsIgnorecase()
//                String str1="bunty";
//                String str2=new String("BUNTY");
//                if (sr1.equals(sr2)){
//                    System.out.println("both strings are equal");
//                }else{
//                    System.out.println("both strings are not equal");
//                }
////       Taking input in string:-
//        there are two ways to take input in string
////        1st is sc.next(); this only used to print 1st word of a sentance  before space  only..
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Provide the string content: ");
//        String str=sc.next();
//        System.out.println("Value: "+str);
////      2nd is sc.nextLine(); this can  print whole line
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a string: ");
//        String str = sc.nextLine();
//        System.out.println("value: "+str);

//        Converting the String in character array:-
//        String name="LOVETHEWAYYOULIE";
//        char[] charArray = name.toCharArray();
//        for (char ch : charArray) {
//            System.out.println("Name to character: " + ch);
//        }

//        Using split method to split the string:-
//        String name ="I,Am,Suryam,Tomar";
//        String[] word=name.split(",");
//        for (String word1 : word) {
//            System.out.println(word1);
//        }

//        Replacing the old character into new character:-
//        String name="Suiyam";
//        name =name.replace("l","r");
//        System.out.println(name);


//// Practice question's:-
//        String firstName="Suryam is a good boy";
//        String secondName="TOMAR";
//        String thirdName=" ";
//        String fourthName="    suryam  ";
//        System.out.println(firstName.length()+" "+secondName.length());
//        System.out.println(firstName.charAt(2));
//        System.out.println(secondName.substring(0,3));
//        System.out.println(firstName.contains(secondName));
//        System.out.println(thirdName.length());
//        //empty-> length=0
//        System.out.println(thirdName.isEmpty());
//        //blank ->empty or sirf string spaces ho
//        System.out.println(thirdName.isBlank());
//        System.out.println(fourthName.trim());
//        System.out.println(fourthName);
//        System.out.println(firstName.toUpperCase());
//        System.out.println(secondName.toLowerCase());
//        System.out.println(firstName.startsWith("is"));
//        System.out.println(firstName.endsWith("boy"));
//
//
//
////        using valueoff to add string to integer value
//
//        int num =1125;
//        String str=String.valueOf(num);
//        System.out.println(str);
//        System.out.println(num+1);
//        System.out.println(str+1);
//
////        convert string value into character array
//        String name ="Bunty";
//        char[] crr = name.toCharArray();
//        //print the crr array
//        for(char cr:crr){
//            System.out.println("Value of char: "+cr);
//        }
//
////        using split method to break the String in pieces
//        String yoo="My Name is Suryam Tomar ";
//        String [] yrr=yoo.split(" ");
//        for(String yr:yrr){
//            System.out.println("Value of yr: "+yr);
//        }
////         using replace method to convert new character in old character
//        String str2="hello";
//        str2=str2.replace("h","H");
//        System.out.println(str2);

//        practice:-
        //problem1 print each character of the String..
        String str="love";
        int n=str.length();
      for(int i=0;i<n;i++){
          char ch=str.charAt(i);
          System.out.println(ch);
      }
      //problem2 count length of string without using length();








    }

}



