import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VotingSystem vs = new VotingSystem();

        while (true) {
            System.out.println("\n===== ONLINE VOTING SYSTEM =====");
            System.out.println("1. Register Voter");
            System.out.println("2. Add Candidate");
            System.out.println("3. Cast Vote");
            System.out.println("4. Show Results");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter Voter ID: ");
                    String vid = sc.next();
                    System.out.print("Enter Voter Name: ");
                    String vname = sc.next();
                    vs.registerVoter(vid, vname);
                    break;

                case 2:
                    System.out.print("Enter Candidate ID: ");
                    String cid = sc.next();
                    System.out.print("Enter Candidate Name: ");
                    String cname = sc.next();
                    System.out.print("Enter Party Name: ");
                    String party = sc.next();
                    vs.addCandidate(cid, cname, party);
                    break;

                case 3:
                    System.out.print("Enter Your Voter ID: ");
                    String voterId = sc.next();
                    System.out.print("Enter Candidate ID to Vote: ");
                    String candidateId = sc.next();
                    vs.castVote(voterId, candidateId);
                    break;

                case 4:
                    vs.showResults();
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    System.exit(0);
            }
        }
    }
}