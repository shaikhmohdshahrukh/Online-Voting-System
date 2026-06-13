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
import com.onlineVotingSystem.dtos.CandidateDto;
import com.onlineVotingSystem.entites.Candidate;
import com.onlineVotingSystem.entites.Election;
import com.onlineVotingSystem.services.CandidateService;
import com.onlineVotingSystem.services.ElectionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
public class CandidateController {

	@Autowired
	public CandidateService candidateService;
	
	@Autowired
	public ElectionService electionService;
	
	@Operation(
			summary = "Get All Candidate REST API",
			description = "Get All Candidates REST API is used to get a all the condidates from the database"
	)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP Status 200 SUCCESS"
	)
	@GetMapping("/candidates")
	public List<Candidate> getAllCandidates(@RequestBody Candidate candidate){
		return  candidateService.getAllCandidates(candidate);
	}
	
	@Operation(
			summary = "Get Candidate By ID REST API",
			description = "Get Candidate By ID REST API is used to get a single candidate from the database"
	)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP Status 200 SUCCESS"
	)
	@GetMapping("/candidates/{candidateId}")
	public ResponseEntity<?> getByCandidateId(@PathVariable Long candidateId){
		Optional<Candidate> optionalCandidate = candidateService.getCandidateById(candidateId);
		if (optionalCandidate.isPresent()) 
			return new ResponseEntity<Candidate>(optionalCandidate.get(), HttpStatus.OK);
		else
			return new ResponseEntity<String>("Candidate Not Found", HttpStatus.NOT_FOUND);
	}
	
	@Operation(
			summary = "Create Candidate REST API",
			description = "Create Candidate REST API is used to save candidate in a database"
	)
	@ApiResponse(
			responseCode = "201",
			description = "HTTP Status 201 CREATED"
	)
	@PostMapping("/candidates")
	public ResponseEntity<?> createCandidate(@RequestBody CandidateDto candidateDto){
		Candidate candidate = candidateDto.getCandidate();
		Optional<Election> election = electionService.getElectionById(candidateDto.getElectionId());
		candidate.setElection(election.get());
		candidateService.createCandidate(candidate);
		return new ResponseEntity<Void>(HttpStatus.CREATED);	
	}
	
	@Operation(
			summary = "Update Candidate REST API",
			description = "Update Candidate REST API is used to update a particular candidate in the database"
	)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP Status 200 SUCCESS"
	)
	@PutMapping("/candidates/{candidateId}")
	public ResponseEntity<?> updateCandidate(@RequestBody CandidateDto candidateDto){
		Candidate candidate = candidateDto.getCandidate();
		Optional<Election> election = electionService.getElectionById(candidateDto.getElectionId());
		candidate.setElection(election.get());
		candidate = candidateService.createCandidate(candidate);
		return new ResponseEntity<Candidate>(candidate, HttpStatus.OK);
	}
	
	@Operation(
			summary = "Delete Candidate REST API",
			description = "Delete Candidate REST API is used to delete a particular candidate from the database"
	)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP Status 200 SUCCESS"
	)
	@DeleteMapping("/candidates/{candidateId}")
	public ResponseEntity<?> deleteByCandidateId(@PathVariable Long candidateId){
		candidateService.deleteCandidateById(candidateId);
		return new ResponseEntity<String>("Deleted Candidate SccessFully", HttpStatus.NO_CONTENT);
	}
}
