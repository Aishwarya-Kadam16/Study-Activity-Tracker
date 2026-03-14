package studymanager;

import java.io.FileWriter;
import java.time.LocalDate;
import java.util.*;

public class StudyTracker {
    public ArrayList<StudyLog> Database = new ArrayList<>();

    public void InsertLog() {
        Scanner sobj = new Scanner(System.in);

        System.out.println("-------------------------------------------");
        System.out.println("---- Enter valid details of your study ----");
        System.out.println("-------------------------------------------");

        LocalDate Dateobj = LocalDate.now();

        System.out.println("Please enter the name of subject like C/C++/Java/Python");
        String sub = sobj.nextLine();

        System.out.println("Enter the time period of your study in hours");
        double dur = sobj.nextDouble();
        sobj.nextLine();

        System.out.println("Please provide the description of your study");
        String desc = sobj.nextLine();

        StudyLog studyobj = new StudyLog(Dateobj, sub, dur, desc);
        Database.add(studyobj);

        System.out.println("Study log gets stored successfully");
        System.out.println("-------------------------------------------");
    }

    public void DisplayLog() {
        System.out.println("-------------------------------------------");

        if (Database.isEmpty()) {
            System.out.println("----------- Nothing to display ------------");
            System.out.println("-------------------------------------------");
            return;
        }

        System.out.println("-- Log report of Marvellous Study Tracker -");
        System.out.println("-------------------------------------------");

        for (StudyLog s : Database) {
            System.out.println(s);
        }

        System.out.println("-------------------------------------------");
    }

    public void ExportCSV() {
        if (Database.isEmpty()) {
            System.out.println("-------------------------------------------");
            System.out.println("------------ Nothing to export ------------");
            System.out.println("-------------------------------------------");
            return;
        }

        String Filename = "MarvellousStudyTracker.csv";

        try (FileWriter fwobj = new FileWriter(Filename)) {
            fwobj.write("Date,Subject,Duration,Description\n");

            for (StudyLog s : Database) {
                fwobj.write(s.getDate() + "," +
                        s.getSubject().replace(",", " ") + "," +
                        s.getDuration() + "," +
                        s.getDescription().replace(",", " ") + "\n");
            }

            System.out.println("Data gets exported in CSV : " + Filename);
        } catch (Exception eobj) {
            System.out.println("Exception occurred in CSV handling");
        }
    }

    public void SummaryByDate() {
        System.out.println("-------------------------------------------");

        if (Database.isEmpty()) {
            System.out.println("Nothing to display as database is empty");
            System.out.println("-------------------------------------------");
            return;
        }

        System.out.println("----Summary by Date from study tracker-----");
        System.out.println("-------------------------------------------");

        TreeMap<LocalDate, Double> tobj = new TreeMap<>();

        for (StudyLog sobj : Database) {
            LocalDate lobj = sobj.getDate();
            double d = sobj.getDuration();

            tobj.put(lobj, tobj.getOrDefault(lobj, 0.0) + d);
        }

        for (LocalDate l : tobj.keySet()) {
            System.out.println("Date : " + l + " | Total study duration : " + tobj.get(l));
        }

        System.out.println("-------------------------------------------");
    }

    public void SummaryBySubject() {
        System.out.println("-------------------------------------------");

        if (Database.isEmpty()) {
            System.out.println("Nothing to display as database is empty");
            System.out.println("-------------------------------------------");
            return;
        }

        System.out.println("--Summary by Subject from study tracker--");
        System.out.println("-------------------------------------------");

        TreeMap<String, Double> tobj = new TreeMap<>();

        for (StudyLog sobj : Database) {
            String s = sobj.getSubject();
            double d = sobj.getDuration();

            tobj.put(s, tobj.getOrDefault(s, 0.0) + d);
        }

        for (String str : tobj.keySet()) {
            System.out.println("Subject : " + str + " | Total study duration : " + tobj.get(str));
        }

        System.out.println("-------------------------------------------");
    }
}