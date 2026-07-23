package project;

public class Candidate {

    private int candidateid;
    private String candidatename;
    private int votes;

    public Candidate(int i, String candidatename) {
        this.candidateid = i;
        this.candidatename = candidatename;
        this.votes = 0;
    }

    public int getCandidateid() {
        return candidateid;
    }

    public String getCandidatename() {
        return candidatename;
    }

    public int getVotes() {
        return votes;
    }

    public void addVote() {
        votes++;
    }
}