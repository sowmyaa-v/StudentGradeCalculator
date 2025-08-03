import java.util.Scanner;

public class StudentGradeCalculator
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //to take number of subjects
        System.out.println("Enter the number of Subjects: ");
        int numSubjects = sc.nextInt();
        int[] marks = new int[numSubjects];
        int totalMarks = 0;

        //marks for each subject
        for(int i =0; i < numSubjects; i++){
            System.out.println("Enter marks for subject "+(i+1)+ "(out of 100): ");
            marks[i] = sc.nextInt();

            //to ensure that given marks are between 0 and 100
            while(marks[i]<0 || marks[i]>100){
                System.out.println("Invalid marks. Please enter again: ");
                marks[i] = sc.nextInt();
                
            }
            totalMarks += marks[i];
        }

        //to calculate average percentage
        double avgPercentage = (double) totalMarks / numSubjects;

        //calculating grade
        char grade;
        if(avgPercentage >= 90){
            grade='A';
        }
        else if(avgPercentage >= 80){
            grade = 'B';
        }
        else if(avgPercentage >= 70){
            grade = 'C';
        }
        else if(avgPercentage >= 60){
            grade = 'D';
        }
        else{
            grade = 'F';
        }

        //to display results
        System.out.println("\n -------- RESULT --------");
        System.out.println("Total Marks are: "+totalMarks+", out of"+(numSubjects *   100));
        System.out.println("Average Percentage is: "+ String.format("%.2f", avgPercentage) + "%");
        System.out.println("Grade secured: "+grade);

    }
}
