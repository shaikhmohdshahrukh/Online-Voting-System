package com.onlineVotingSystem.entites;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.TableGenerator;

@Entity
public class Vote {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "table-generator")
	@TableGenerator(name = "table-generator", table = "vote_ids", pkColumnName = "seq_id", valueColumnName = "seq_value")
	public Long voteId;
	public LocalDateTime voteTime;
	public Long userId;

	@ManyToOne
	@JoinColumn(name = "candidate_id", referencedColumnName = "candidateId") // Foreign key linking to the Movie entity
	public Candidate candidate;


	public Vote() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Vote(Long voteId, LocalDateTime voteTime, Long userId, Candidate candidate) {
		super();
		this.voteId = voteId;
		this.voteTime = voteTime;
		this.userId = userId;
		this.candidate = candidate;
	}


	public Vote(Long voteId, Long userId, Candidate candidate) {
		super();
		this.voteId = voteId;
		this.userId = userId;
		this.candidate = candidate;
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

	public Candidate getCandidate() {
		return candidate;
	}

	public void setCandidate(Candidate candidate) {
		this.candidate = candidate;
	}

	@Override
	public String toString() {
		return "Vote [voteId=" + voteId + ", voteTime=" + voteTime + ", userId=" + userId + ", candidate=" + candidate
				+ "]";
	}

	
}
