package newPackage;
import java.util.Scanner;

public class Task2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of Subjects -:");
		int n=sc.nextInt();
		int[] marks=new int[n];
		int totalMarks=0;
		for(int i=0;i<n;i++) {
			System.out.println("Enter marks obtained in subject :"+(i+1)+"(out of 100 )");
			marks[i]=sc.nextInt();
			totalMarks+=marks[i];
		}
		double averagePercentage=(double)totalMarks/n;
		char grade;
		if(averagePercentage>=90) {
			grade='A';
		}
		else if(averagePercentage>=80) {
			grade='B';
		}
		else if(averagePercentage>=70) {
			grade='C';
		}
		else if(averagePercentage>=60) {
			grade='D';
		}
		else {
			grade='F';
		}
		System.out.println("------Results-----:");
		System.out.println("TotalMarks = "+totalMarks);
		System.out.println("Average Percentage = "+averagePercentage+"%");
		System.out.println("Grade = "+grade);
		sc.close();
		
	}

}
