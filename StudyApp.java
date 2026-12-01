import java.util.*;
import java.time.LocalDate;

/*
========================================
Study Helper
CS 19300 Final Project
========================================

Originally developed for AP Computer Science Principles.

Program Purpose:
This program allows a user to track study sessions,
measure time spent studying, store session data,
and collect rewards based on study duration.

Rewards are calculated after every set of 3 sessions.
========================================
*/

public class StudyApp {

    // DATA ABSTRACTION (LIST)
    // Stores all study sessions within the current set.
    // An ArrayList allows sessions to be added dynamically
    // and cleared after each completed set.
    static ArrayList<StudySession> currentSet = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        Scanner key = new Scanner(System.in);

        // ================================
        // INTRODUCTION + USER INPUT
        // ================================

        System.out.println("=== Study Tracker App ===");
        System.out.println("Track your study sessions and earn rewards.");
        System.out.println("Every 3 sessions = 1 set. Rewards are calculated after each set.");
        System.out.println("Press ENTER to begin.");
        key.nextLine();

        // ================================
        // COLLECT STUDY SESSIONS
        // Loops until the user exits.
        // ================================

        while (true) {

            // Method call (procedure use)
            StudySession session = createSession(key);
            currentSet.add(session);

            System.out.println("Stored! (" + currentSet.size() + "/3)");

            // ================================
            // CHECKPOINT OUTPUT
            // Once the user has completed 3 sessions,
            // rewards are calculated.
            // ================================

            if (currentSet.size() == 3) {
                System.out.println("\n=== SET COMPLETE ===");

                // Method call
                calculateAndDisplayRewards();

                // Reset the list so the user can begin a new set.
                currentSet.clear();

                System.out.println("\nStart a new set? Press ENTER to continue or type 'no' to exit.");
                String choice = key.nextLine();

                if (choice.equalsIgnoreCase("no")) {
                    System.out.println("Exiting program.");
                    break;
                }
            }
        }
    }

    // ============================================
    // METHOD 1: Creates one study session
    // Includes USER INPUT + OUTPUT
    // ============================================

    public static StudySession createSession(Scanner key) throws Exception {

        System.out.print("\nEnter subject: ");
        String subject = key.nextLine();

        System.out.print("Enter journal: ");
        String journal = key.nextLine();

        // Method call to run a timer
        int duration = runTimer(key);

        System.out.println("Session Complete!");

        return new StudySession(subject, duration, journal, LocalDate.now());
    }

    // ============================================
    // METHOD 2: Timer logic
    // Uses System.currentTimeMillis() to track
    // the start and end time of a study session.
    // Includes ITERATION (loop)
    // ============================================

    public static int runTimer(Scanner key) throws Exception {

        System.out.println("Press ENTER to start studying...");
        key.nextLine();

        long startTime = System.currentTimeMillis();

        System.out.println("Studying... Press ENTER to stop.");

        // LOOP (Iteration)
        // Continuously updates and displays a live timer.
        // Runs until user input becomes available.
        // The method then calculates and returns the
        // total time spent studying.

        while (System.in.available() == 0) {

            long current = System.currentTimeMillis();

            // Convert milliseconds into seconds.
            int totalSeconds = (int)((current - startTime) / 1000);

            int minutes = totalSeconds / 60;
            int seconds = totalSeconds % 60;

            // OUTPUT (visual)
            // Use \r to update the timer on the same line
            // instead of printing a new line every second.
            System.out.printf("\rTime Studied: %02d:%02d", minutes, seconds);

            // Pause for one second to avoid continuously
            // updating the timer and wasting processing resources.
            Thread.sleep(1000);
        }

        key.nextLine();
        System.out.println();

        long endTime = System.currentTimeMillis();

        return (int)((endTime - startTime) / 1000);
    }

    // ============================================
    // MAIN ALGORITHM METHOD
    // Loops through all study sessions and assigns rewards.
    // Includes:
    // - SEQUENCING
    // - ITERATION
    // - METHOD CALLS
    // ============================================

    public static void calculateAndDisplayRewards() {

        // ITERATION
        for (StudySession s : currentSet) {

            // METHOD CALL (procedure)
            String reward = calculateReward(s.getDuration());

            // OUTPUT
            System.out.println(s.getSubject() + " → " + reward);
        }
    }

    // ============================================
    // REQUIRED PROCEDURE
    // Calculates rewards based on time spent studying.
    // Includes:
    // - PARAMETER
    // - RETURN VALUE
    // - SELECTION (if/else)
    //
    // NOTE: Time thresholds are measured in seconds
    // to make testing easier. The intended final version
    // will use longer study durations.
    // ============================================

    public static String calculateReward(int time) {

        // SELECTION
        if (time >= 60) {
            return "Gold";

        } else if (time >= 45) {
            return "Silver";

        } else if (time >= 25) {
            return "Bronze";

        } else {
            return "No Reward";
        }
    }

    // ============================================
    // CLASS: StudySession
    // Defines a StudySession object used throughout
    // the main program.
    //
    // A separate class keeps all information about
    // one study session together instead of using
    // multiple separate lists.
    //
    // This also makes it easier to implement future
    // features such as permanent storage and statistics.
    // ============================================

    private static class StudySession {

        private String subject;
        private int duration;
        private String journal;
        private LocalDate date;

        public StudySession(String subject, int duration, String journal, LocalDate date) {
            this.subject = subject;
            this.duration = duration;
            this.journal = journal;
            this.date = date;
        }

        public int getDuration() {
            return duration;
        }

        public String getSubject() {
            return subject;
        }
    }
}