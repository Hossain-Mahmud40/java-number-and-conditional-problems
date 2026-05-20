import java.util.Scanner;

public class SalesTaxCalculator {
  public static void main(String[] args){ Scanner sc=new Scanner(System.in); double total=sc.nextDouble(); double tax=0; if(total>=500){ tax=total*0.10; } else if(total>=200){ tax=total*0.05; } else if(total>=100){ tax=total*0.02; } System.out.println(total+tax); }
}
