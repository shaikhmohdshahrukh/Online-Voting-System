package com.onlineVotingSystem.controllers;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.onlineVotingSystem.dtos.VoteDto;
import com.onlineVotingSystem.entites.Candidate;
import com.onlineVotingSystem.entites.Vote;
import com.onlineVotingSystem.services.CandidateService;
import com.onlineVotingSystem.services.VoteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
public class VoteController {

	@Autowired
	public VoteService voteService;

	@Autowired
	public CandidateService candidateService;

	
	@Operation(
			summary = "Get All Vote REST API",
			description = "Get All Votes REST API is used to get a all the votes from the database"
	)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP Status 200 SUCCESS"
	)
	@GetMapping("/votes")
	public List<Vote> getAllVotes(@RequestBody Vote vote) {
		return voteService.getAllVotes(vote);
	}

	@Operation(
			summary = "Get Vote By ID REST API",
			description = "Get Vote By ID REST API is used to get a single vote from the database"
	)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP Status 200 SUCCESS"
	)
	@GetMapping("/votes/{voteId}")
	public ResponseEntity<?> getByVoteId(@PathVariable Long voteId) {
		Optional<Vote> optionalVote = voteService.getVoteById(voteId);
		if (optionalVote.isPresent())
			return new ResponseEntity<Vote>(optionalVote.get(), HttpStatus.OK);
		else
			return new ResponseEntity<String>("Vote Not Fount", HttpStatus.NOT_FOUND);
	}
	
	
	@Operation(
			summary = "Create Vote REST API",
			description = "Create Vote REST API is used to save vote in a database"
	)
	@ApiResponse(
			responseCode = "201",
			description = "HTTP Status 201 CREATED"
	)
	@PostMapping("/votes")
	public ResponseEntity<?> createVote(@RequestBody VoteDto voteDto){
		Vote vote = voteDto.getVote();
		Optional<Candidate> candidate = candidateService.getCandidateById(voteDto.getCandidateId());
		vote.setCandidate(candidate.get());
		voteService.createVote(vote);
		return new ResponseEntity<Void>(HttpStatus.CREATED);
	} 
	
	@Operation(
			summary = "Update Vote REST API",
			description = "Update Vote REST API is used to update a particular vote in the database"
	)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP Status 200 SUCCESS"
	)
	@PutMapping("/votes/{voteId}")
	public ResponseEntity<?> updateVote(@RequestBody VoteDto voteDto){
		Vote vote = voteDto.getVote();
		Optional<Candidate> candidate = candidateService.getCandidateById(voteDto.getCandidateId());
		vote.setCandidate(candidate.get());
		vote = voteService.createVote(vote);
		return new ResponseEntity<Vote>(vote, HttpStatus.OK);
	}
	
	
	@Operation(
			summary = "Delete Vote REST API",
			description = "Delete Vote REST API is used to delete a particular vote from the database"
	)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP Status 200 SUCCESS"
	)
	@DeleteMapping("/votes/{voteId}")
	public ResponseEntity<?> deleteByVoteId(@PathVariable Long voteId){
		voteService.deleteVoteById(voteId);
		return new ResponseEntity<String>("Deleted Vote SccessFully", HttpStatus.NO_CONTENT);
	}
	

}
