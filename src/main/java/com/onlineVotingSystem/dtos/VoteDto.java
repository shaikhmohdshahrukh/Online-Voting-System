package com.onlineVotingSystem.dtos;

import java.time.LocalDateTime;

import com.onlineVotingSystem.entites.Vote;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Vote Entite Information ")
public class VoteDto {

	 	private Long voteId;
	 	
	 	@Schema(description = "Vote -  voteTime")
	    @NotNull(message = "Vote time is required")
	    private LocalDateTime voteTime;

	    @NotNull(message = "User ID is required")
	    private Long userId;

	    @NotNull(message = "Candidate ID is required")
	    private Long candidateId;
	
	

	public VoteDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	

	public VoteDto(Long voteId, LocalDateTime voteTime, Long userId, Long candidateId) {
		super();
		this.voteId = voteId;
		this.voteTime = voteTime;
		this.userId = userId;
		this.candidateId = candidateId;
	}
	


	public Long getVoteId() {
		return voteId;
	}


	public void setVoteId(Long voteId) {
		this.voteId = voteId;
	}


	public LocalDateTime getVoteTime() {
		return voteTime;
	}


	public void setVoteTime(LocalDateTime voteTime) {
		this.voteTime = voteTime;
	}


	public Long getUserId() {
		return userId;
	}


	public void setUserId(Long userId) {
		this.userId = userId;
	}


	public Long getCandidateId() {
		return candidateId;
	}


	public void setCandidateId(Long candidateId) {
		this.candidateId = candidateId;
	}


	public Vote getVote() {
		// TODO Auto-generated method stub
		return new Vote(voteId, voteTime, userId, null);
	}


	@Override
	public String toString() {
		return "VoteDto [voteId=" + voteId + ", voteTime=" + voteTime + ", userId=" + userId + ", candidateId="
				+ candidateId + "]";
	}

	
}
