package project;

import java.util.HashMap;

public class Voting {

    HashMap<Integer, Voter> voters = new HashMap<>();
    HashMap<Integer, Candidate> candidates = new HashMap<>();

    public Voting() {

        voters.put(101, new Voter(101, "Gokul"));
        voters.put(102, new Voter(102, "Arun"));
        voters.put(103, new Voter(103, "Priya"));

        candidates.put(1, new Candidate(1, "Ramesh"));
        candidates.put(2, new Candidate(2, "Suresh"));
        candidates.put(3, new Candidate(3, "Karthik"));
    }

    public void castVote(int voterId, int candidateId)
            throws InvalidVoterException {

        if (!voters.containsKey(voterId))
            throw new InvalidVoterException("Invalid Voter ID");

        Voter voter = voters.get(voterId);

        if (voter.isVoted())
            throw new InvalidVoterException("You have already voted.");

        Candidate candidate = candidates.get(candidateId);

        if (candidate == null)
            throw new InvalidVoterException("Invalid Candidate ID");

        candidate.addVote();
        voter.setVoted(true);

        System.out.println("Vote Cast Successfully.");
    }

    public void showCandidates() {

        System.out.println("\nCandidates");

        for (Candidate c : candidates.values()) {
            System.out.println(c.getCandidateid() + ". "
                    + c.getCandidatename());
        }
    }

    public void showResults() {

        System.out.println("\nVoting Result");

        for (Candidate c : candidates.values()) {
            System.out.println(c.getCandidatename()
                    + " -> " + c.getVotes() + " Votes");
        }
    }
}