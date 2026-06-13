package com.onlineVotingSystem.entites;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.TableGenerator;

@Entity
public class Election {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "table-generator")
	@TableGenerator(name = "table-generator", table = "election_ids", pkColumnName = "seq_id", valueColumnName = "seq_value")
	private Long electionId;
	private String title;
	private LocalDateTime startTime;
	private LocalDateTime endTime;
	private Long userId;

	public Election() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Election(Long electionId, String title, LocalDateTime startTime, LocalDateTime endTime) {
		super();
		this.electionId = electionId;
		this.title = title;
		this.startTime = startTime;
		this.endTime = endTime;
	}

	public Election(Long electionId, String title, LocalDateTime startTime, LocalDateTime endTime, Long userId) {
		super();
		this.electionId = electionId;
		this.title = title;
		this.startTime = startTime;
		this.endTime = endTime;
		this.userId = userId;
	}

	public Long getElectionId() {
		return electionId;
	}

	public void setElectionId(Long electionId) {
		this.electionId = electionId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}

	public LocalDateTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	@Override
	public String toString() {
		return "Election [electionId=" + electionId + ", title=" + title + ", startTime=" + startTime + ", endTime="
				+ endTime + ", userId=" + userId + "]";
	}

}
