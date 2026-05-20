import java.util.Scanner;

public class PatternChoiceMenu {
  public static void main(String[] args){ Scanner sc=new Scanner(System.in); int choice=sc.nextInt(); int n=sc.nextInt(); if(choice==1){ for(int i=1;i<=n;i++){ for(int j=1;j<=i;j++){ System.out.print("*"); } System.out.println(); } } else{ for(int i=n;i>=1;i--){ for(int j=1;j<=i;j++){ System.out.print("*"); } System.out.println(); } } }
}
