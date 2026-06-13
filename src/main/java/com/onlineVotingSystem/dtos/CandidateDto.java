package com.onlineVotingSystem.dtos;

import com.onlineVotingSystem.entites.Candidate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Candidate Entite Information ")
//	Note:
//	@NotBlank only works on String
//	@NotNull is used for Integer
//	@Min and @Max ensure 6-digit pincode

public class CandidateDto {

	private Long condidateId;

	@Schema(description = "Candidate -  name")
	@NotBlank(message = "Name is mandatory")
	private String name;

	@Schema(description = "Candidate -  party")
	@NotBlank(message = "Party is mandatory")
	private String party;

	@Schema(description = "Candidate -  symbol")
	@NotBlank(message = "Symbol is mandatory")
	private String symbol;

	@Schema(description = "Candidate -  voteCount")
	@Min(value = 0, message = "Vote count must be zero or more")
	private int voteCount;

	@NotNull(message = "User ID is required")
	private Long userId;

	@NotNull(message = "Election ID is required")
	private Long electionId;

	public CandidateDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CandidateDto(Long condidateId, String name, String party, String symbol, int voteCount, Long userId,
			Long electionId) {
		super();
		this.condidateId = condidateId;
		this.name = name;
		this.party = party;
		this.symbol = symbol;
		this.voteCount = voteCount;
		this.userId = userId;
		this.electionId = electionId;
	}

	public Long getCondidateId() {
		return condidateId;
	}

	public void setCondidateId(Long condidateId) {
		this.condidateId = condidateId;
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

	public Long getElectionId() {
		return electionId;
	}

	public void setElectionId(Long electionId) {
		this.electionId = electionId;
	}

	@Override
	public String toString() {
		return "CandidateDto [condidateId=" + condidateId + ", name=" + name + ", party=" + party + ", symbol=" + symbol
				+ ", voteCount=" + voteCount + ", userId=" + userId + ", electionId=" + electionId + "]";
	}

	public Candidate getCandidate() {
		// TODO Auto-generated method stub
		return new Candidate(condidateId, name, party, symbol, voteCount, userId, null);
	}

}
