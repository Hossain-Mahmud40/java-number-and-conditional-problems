import java.util.Scanner;

public class CalorieBonusCalculator {
  public static void main(String[] args){ Scanner sc=new Scanner(System.in); int exercise=sc.nextInt(); if(exercise>3){ exercise=3; } int sum=0; for(int i=1;i<=exercise;i++){ int calorie=sc.nextInt(); if(calorie>350){ calorie+=calorie/2; } sum+=calorie; } System.out.println((double)sum/exercise); }
}
