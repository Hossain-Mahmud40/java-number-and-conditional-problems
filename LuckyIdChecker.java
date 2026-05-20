import java.util.Scanner;

public class LuckyIdChecker {
  public static void main(String[] args){ Scanner sc=new Scanner(System.in); int id=sc.nextInt(); if(id<=0){ System.out.println("Invalid"); return; } while(id>1){ if(id%2!=0){ System.out.println("Not Lucky"); return; } id/=2; } System.out.println("Lucky"); }
}
