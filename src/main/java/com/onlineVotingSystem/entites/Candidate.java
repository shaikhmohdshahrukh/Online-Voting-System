package com.onlineVotingSystem.entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.TableGenerator;

@Entity
public class Candidate {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "table-generator")
	@TableGenerator(name = "table-generator", table = "candidate_ids", pkColumnName = "seq_id", valueColumnName = "seq_value")
	public Long candidateId;
	public String name;
	public String party;
	public String symbol;
	public int voteCount;
	public Long userId;

	@ManyToOne
	@JoinColumn(name = "election_id", referencedColumnName = "electionId") // Foreign key linking to the Movie entity
	public Election election;

	public Candidate() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Candidate(Long candidateId, String name, String party, String symbol, int voteCount) {
		super();
		this.candidateId = candidateId;
		this.name = name;
		this.party = party;
		this.symbol = symbol;
		this.voteCount = voteCount;
	}

	public Candidate(Long candidateId, String name, String party, String symbol, int voteCount, Long userId, Election election) {
		super();
		this.candidateId = candidateId;
		this.name = name;
		this.party = party;
		this.symbol = symbol;
		this.voteCount = voteCount;
		this.userId = userId;
		this.election = election;
	}

	public Long getcandidateId() {
		return candidateId;
	}

	public void setcandidateId(Long candidateId) {
		this.candidateId = candidateId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getParty() {
		return party;
	}

	public void setParty(String party) {
		this.party = party;
	}

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public int getVoteCount() {
		return voteCount;
	}

	public void setVoteCount(int voteCount) {
		this.voteCount = voteCount;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Election getElection() {
		return election;
	}

	public void setElection(Election election) {
		this.election = election;
	}

	@Override
	public String toString() {
		return "Candidate [candidateId=" + candidateId + ", name=" + name + ", party=" + party + ", symbol=" + symbol + ", voteCount="
				+ voteCount + ", userId=" + userId + ", election=" + election + "]";
	}

}
