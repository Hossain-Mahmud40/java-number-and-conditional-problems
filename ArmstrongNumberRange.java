import java.util.Scanner;

public class ArmstrongNumberRange {
  public static void main(String[] args){ Scanner sc=new Scanner(System.in); int start=sc.nextInt(); int end=sc.nextInt(); for(int i=start;i<=end;i++){ int temp=i,digits=0; while(temp!=0){ digits++; temp/=10; } temp=i; int sum=0; while(temp!=0){ int digit=temp%10; int power=1; for(int j=1;j<=digits;j++){ power*=digit; } sum+=power; temp/=10; } if(sum==i){ System.out.println(i); } } }
}
