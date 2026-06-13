package com.onlineVotingSystem.services;

import java.util.List;
import java.util.Optional;

import com.onlineVotingSystem.entites.Vote;


public interface VoteService {
	
	public Vote createVote(Vote vote);
	public Optional<Vote> getVoteById(Long voteId);
	public List<Vote> getAllVotes(Vote vote);
	public Vote updateVote(Vote vote);
	public void deleteVoteById(Long voteId);

}
