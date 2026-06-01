import java.util.Scanner;
public class countword{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the Sentence:");
String text = sc.nextLine();
String[] words = text.trim().split("\\s+");
System.out.println("Word Count:"+words.length);
}
}