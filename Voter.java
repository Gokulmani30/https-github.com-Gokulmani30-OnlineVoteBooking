package project;

public class Voter {
	protected int voterId;
	protected String voterName;
	protected boolean voted;
	
	public Voter(int voterId, String voterName) {
		this.voterId = voterId;
		this.voterName = voterName;
		this.voted = false;
		
	}

	public int getVoterId() {
		return voterId;
	}

	public String getVoterName() {
		return voterName;
	}

	public boolean isVoted() {
		return voted;
	}

	public void setVoted(boolean voted) {
        this.voted = voted;
    }

}
