// CampusLifeApp

import java.util.ArrayList;
public class CampusLife {

    public static void main(String[] args) {

        Main oop = new Main("OOP", "Mr.Daniar", 6);
        Main discrete = new Main("Discrete Math", "Liliya Kadimovna", 5);
        Main english = new Main("English", "Mr.Murrey", 3);

        ArrayList<Main> courses = new ArrayList<>();
        courses.add(oop);
        courses.add(discrete);
        courses.add(english);

        ArrayList<Main2> tasks = new ArrayList<>();
        tasks.add(new Main2("Lab 1", oop, 3, 1));
        tasks.add(new Main2("Project", oop, 8, 5));
        tasks.add(new Main2("HW", discrete, 4, 2));
        tasks.add(new Main2("Essay", english, 2, 0));

        ArrayList<StudySession> sessions = new ArrayList<>();
        sessions.add(new StudySession(oop, 120));
        sessions.add(new StudySession(discrete, 60));
        sessions.add(new StudySession(english, 90));

        System.out.println("cours: ");
        for (Main c : courses) {
            System.out.println(c);
        }

        System.out.println("\n assighment:");

        int totalRemaining = 0;

        for (Main2 t : tasks) {
            System.out.println(t);

            if (t.isUrgent()) {
                System.out.println(" ungent!");
            }

            if (!t.isCompleted()) {
                totalRemaining += t.getEstimatedHours();
            }
        }

        System.out.println("Total remaining hours: " + totalRemaining);

        System.out.println("\n study time: ");

        for (Main c : courses) {

            double totalHours = 0;

            for (StudySession s : sessions) {
                if (s.getCourse() == c) {
                    totalHours += s.hours();
                }
            }

            System.out.println(c.getName() + ": " + totalHours + " hours");
        }

        System.out.println("\nMarking Lab 1 completed...");

        tasks.get(0).markCompleted();
        System.out.println(tasks.get(0));
    }
}
