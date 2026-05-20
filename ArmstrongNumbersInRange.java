import java.util.Scanner;
public class ArmstrongNumbersInRange{
  public static void main(String[]args){
  Scanner sc = new Scanner(System.in);
  
  System.out.print("Enter starting number: ");
  int start = sc.nextInt();
  
  System.out.print("Enter ending number: ");
  int end = sc.nextInt();
  
  System.out.println("Armstrong numbers between " + start + " and " + end + " are:");
  
  for(int i=start;i<=end;i++){
    int temp = i;
    int digits = 0;
    
    while(temp!=0){
      temp = temp/10;
      digits++;
    }
    
    temp = i;
    int sum = 0;
    
    while(temp!=0){
      int digit = temp%10;
      
      int power = 1;
      for(int j=1;j<=digits;j++){
        power = power*digit;
      }
      
      sum = sum + power;
      temp = temp/10;
    }
    
    if(sum==i){
      System.out.println(i);
    }
  }
  
  }
}
