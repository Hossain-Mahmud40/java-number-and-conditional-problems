import java.util.Scanner;

public class SumOfEvenOddRange {
  public static void main(String[] args){ Scanner sc=new Scanner(System.in); int start=sc.nextInt(); int end=sc.nextInt(); int even=0,odd=0; for(int i=start;i<=end;i++){ if(i%2==0){ even+=i; } else{ odd+=i; } } System.out.println(even); System.out.println(odd); }
}
