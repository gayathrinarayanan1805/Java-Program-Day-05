import java.util.Scanner;
public class compare{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter first string:");
String str1 = sc.nextLine().toLowerCase();
System.out.println("Enter second string:");
String str2 = sc.nextLine().toLowerCase();
if(str1.equals(str2)){
System.out.println("Strings are equals");
}else{
System.out.println("Strings are not equal");
}
}
}