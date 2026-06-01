public class missing{
public static void main(String[] args){
int[] arr = {1,2,3,5};
int n = 5;
int expectedsum = n*(n+1)/2;
int actualsum = 0;
for(int num:arr){
actualsum+=num;
}
int miss = expectedsum - actualsum;
System.out.println("Missing Number:"+miss);
}
}