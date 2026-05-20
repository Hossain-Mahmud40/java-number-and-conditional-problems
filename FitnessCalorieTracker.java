import java.util.Scanner;
public class FitnessCalorieTracker{
  public static void main(String[]args){
  Scanner sc = new Scanner(System.in);
  System.out.print("Number of Members: ");
  int numOfMembers = sc.nextInt();
//  System.out.println(numOfMembers);
  for(int i=1;i<=numOfMembers;i++){
  System.out.print("Exercises for Member-" +i+ " : ");
  int exercise = sc.nextInt();
    if(exercise > 3){
        System.out.println("(Can’t do more than 3 exercise)");
        exercise =3; 
    }
    int rawSum =0;
    int caloriesWithBonus=0;
    boolean allLessThan200 = true;
    for(int j = 1; j <= exercise; j++){
    System.out.print("Exercise-" + j + ": ");
    int calorie = sc.nextInt();
    rawSum=rawSum+calorie;
    if(calorie>=200){
    allLessThan200 = false;
    }
    if(calorie>350){
    calorie = calorie + (calorie/2);
    }
    caloriesWithBonus = caloriesWithBonus +calorie;
}
    if(allLessThan200==true){
    caloriesWithBonus = caloriesWithBonus - (caloriesWithBonus/10);
    }
    double rawAvg = (double)rawSum/exercise;
    if(rawAvg>400){
    caloriesWithBonus = caloriesWithBonus + (exercise*50);
    }
    double avgPerDay = (double) caloriesWithBonus / exercise;
    System.out.println("Average calories earned per day for Member-" + i + ": " + avgPerDay);
  }
  
  
  }
}
