package studymanager;

import java.util.Scanner;

public class Study{
    public static void main(String[] args) {
        Scanner sobj = new Scanner(System.in);
        StudyTracker stobj = new StudyTracker();

        System.out.println("-------------------------------------------");
        System.out.println("--- Welcome to Marvellous Study Tracker ---");
        System.out.println("-------------------------------------------");

        int iChoice = 0;

        do {
            System.out.println("Please select appropriate option");
            System.out.println("1 : Insert new study log");
            System.out.println("2 : View all study log");
            System.out.println("3 : Export study log to CSV file");
            System.out.println("4 : Summary of study log by date");
            System.out.println("5 : Summary of study log by subject");
            System.out.println("6 : Exit the application");

            iChoice = sobj.nextInt();

            switch (iChoice) {
                case 1:
                    stobj.InsertLog();
                    break;
                case 2:
                    stobj.DisplayLog();
                    break;
                case 3:
                    stobj.ExportCSV();
                    break;
                case 4:
                    stobj.SummaryByDate();
                    break;
                case 5:
                    stobj.SummaryBySubject();
                    break;
                case 6:
                    System.out.println("-------------------------------------------");
                    System.out.println("Thank you for using Marvellous Study Tracker");
                    System.out.println("-------------------------------------------");
                    break;
                default:
                    System.out.println("Please enter valid option");
                    break;
            }

        } while (iChoice != 6);
    }
}