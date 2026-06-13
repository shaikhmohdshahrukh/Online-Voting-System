package com.onlineVotingSystem.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.onlineVotingSystem.daos.VoteDao;
import com.onlineVotingSystem.entites.Vote;
import com.onlineVotingSystem.services.VoteService;

@Service
public class VoteServiceImpl implements VoteService{

	@Autowired
	public VoteDao voteRepo;
	
	@Override
	public Vote createVote(Vote vote) {
		// TODO Auto-generated method stub
		return voteRepo.save(vote);
	}

	@Override
	public Optional<Vote> getVoteById(Long voteId) {
		// TODO Auto-generated method stub
		return voteRepo.findById(voteId);
	}

	@Override
	public List<Vote> getAllVotes(Vote vote) {
		// TODO Auto-generated method stub
		return voteRepo.findAll();
	}

	@Override
	public Vote updateVote(Vote vote) {
		// TODO Auto-generated method stub
		return voteRepo.save(vote);
	}

	@Override
	public void deleteVoteById(Long voteId) {
		// TODO Auto-generated method stub
		voteRepo.deleteById(voteId);
	}

}
