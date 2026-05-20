import java.util.Scanner;

public class AtmPinAttempts {
  public static void main(String[] args){ Scanner sc=new Scanner(System.in); int correct=1234; for(int i=1;i<=3;i++){ int pin=sc.nextInt(); if(pin==correct){ System.out.println("Access Granted"); return; } else{ System.out.println("Wrong PIN"); } } System.out.println("Account Locked"); }
}
