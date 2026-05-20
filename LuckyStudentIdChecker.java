import java.util.Scanner;
public class LuckyStudentIdChecker{
  public static void main(String[]args){
  Scanner sc = new Scanner(System.in);
  System.out.print("Enter number of students to check: ");
  int numOfStudents = sc.nextInt();
//  System.out.println(result);
  
  for(int i=1;i<=numOfStudents;i++){
    System.out.print("Enter student ID: ");
    int studentID = sc.nextInt();
    if(studentID <= 0){
        System.out.println("Invalid student ID");
        continue;
    }
    while(studentID>1){
      if(studentID % 2 !=0){
      System.out.println("Not Lucky");
      break;
      }
      else{
        studentID = studentID/2;
      }
    }
    if(studentID==1){
      System.out.println("Lucky ID");
    }
  }
  
  }
}
