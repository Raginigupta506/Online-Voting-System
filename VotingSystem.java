import java.util.*;

public class VotingSystem {
    private final String VOTERS_FILE = "voters.txt";
    private final String CANDIDATES_FILE = "candidates.txt";
    private final String VOTES_FILE = "votes.txt";

    public void addCandidate(String id, String name, String party) {
        FileHandler.appendLine(CANDIDATES_FILE, id + "," + name + "," + party);
        System.out.println("Candidate added successfully!");
    }

    public void registerVoter(String id, String name) {
        FileHandler.appendLine(VOTERS_FILE, id + "," + name + ",false");
        System.out.println("Voter registered successfully!");
    }

    public boolean hasVoted(String voterId) {
        List<String> voters = FileHandler.readFile(VOTERS_FILE);
        for (String v : voters) {
            String[] parts = v.split(",");
            if (parts[0].equals(voterId) && parts[2].equals("true")) {
                return true;
            }
        }
        return false;
    }

    public void castVote(String voterId, String candidateId) {
        if (hasVoted(voterId)) {
            System.out.println("You have already voted!");
            return;
        }

        FileHandler.appendLine(VOTES_FILE, voterId + "," + candidateId);

        // Update voter status to hasVoted = true
        List<String> voters = FileHandler.readFile(VOTERS_FILE);
        for (int i = 0; i < voters.size(); i++) {
            String[] parts = voters.get(i).split(",");
            if (parts[0].equals(voterId)) {
                voters.set(i, parts[0] + "," + parts[1] + ",true");
            }
        }
        FileHandler.writeFile(VOTERS_FILE, voters);
        System.out.println("Vote cast successfully!");
    }

    public void showResults() {
        List<String> votes = FileHandler.readFile(VOTES_FILE);
        List<String> candidates = FileHandler.readFile(CANDIDATES_FILE);
        Map<String, Integer> result = new HashMap<>();

        for (String c : candidates) {
            String[] parts = c.split(",");
            result.put(parts[0], 0);
        }

        for (String v : votes) {
            String[] parts = v.split(",");
            result.put(parts[1], result.getOrDefault(parts[1], 0) + 1);
        }

        System.out.println("\nVoting Results:");
        for (String c : candidates) {
            String[] parts = c.split(",");
            System.out.println(parts[1] + " (" + parts[2] + "): " + result.get(parts[0]) + " votes");
        }
    }
}