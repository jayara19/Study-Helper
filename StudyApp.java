import java.util.*;
import java.time.LocalDate;

public class StudyApp {

    static ArrayList<StudySession> currentSet = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        Scanner key = new Scanner(System.in);

        System.out.println("=== Study Tracker App ===");
        System.out.println("Track your study sessions and earn rewards.");
        System.out.println("Every 3 sessions = 1 set. Rewards are calculated after each set.");
        System.out.println("Press ENTER to begin.");
        key.nextLine();

        while (true) {  

            StudySession session = createSession(key);
            currentSet.add(session);

            System.out.println("Stored! (" + currentSet.size() + "/3)");

            if (currentSet.size() == 3) {
                System.out.println("\n=== SET COMPLETE ===");
                calculateAndDisplayRewards();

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

    public static StudySession createSession(Scanner key) throws Exception {

        System.out.print("\nEnter subject: ");
        String subject = key.nextLine();

        System.out.print("Enter journal: ");
        String journal = key.nextLine();

        int duration = runTimer(key);

        System.out.println("Session Complete!");

        return new StudySession(subject, duration, journal, LocalDate.now());
    }

    public static int runTimer(Scanner key) throws Exception {

        System.out.println("Press ENTER to start studying...");
        key.nextLine();

        long startTime = System.currentTimeMillis();
        System.out.println("Studying... Press ENTER to stop.");

        while (System.in.available() == 0) {
            long current = System.currentTimeMillis();
            int totalSeconds = (int)((current - startTime) / 1000);

            int minutes = totalSeconds / 60;
            int seconds = totalSeconds % 60;

            System.out.print("\rTime Studied: " + String.format("%02d:%02d", minutes, seconds) + "   ");

            Thread.sleep(1000);
        }

        key.nextLine();
        System.out.println();

        long endTime = System.currentTimeMillis();
        return (int)((endTime - startTime) / 1000);
    }

    public static void calculateAndDisplayRewards() {

        for (StudySession s : currentSet) {
            String reward = calculateReward(s.getDuration());
            System.out.println(s.getSubject() + " → " + reward);
        }
    }

    public static String calculateReward(int time) {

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