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
import com.onlineVotingSystem.entites.Election;
import com.onlineVotingSystem.services.ElectionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
public class ElectionController {

	@Autowired
	public ElectionService electionService;
	
	
	@Operation(
			summary = "Get All Election REST API",
			description = "Get All Elections REST API is used to get a all the elections from the database"
	)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP Status 200 SUCCESS"
	)
	@GetMapping("/elections")
	public List<Election> getAllElection(@RequestBody Election election){
		return electionService.getAllElections(election);
	}
	
	@Operation(
			summary = "Create Election REST API",
			description = "Create Election REST API is used to save election in a database"
	)
	@ApiResponse(
			responseCode = "201",
			description = "HTTP Status 201 CREATED"
	)
	@PostMapping("/elections")
	public ResponseEntity<Election> createElection(@RequestBody Election election){
		election = electionService.createElection(election);
		return new ResponseEntity<Election>(HttpStatus.OK);
	}
	
	@Operation(
			summary = "Get Election By ID REST API",
			description = "Get Election By ID REST API is used to get a single election from the database"
	)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP Status 200 SUCCESS"
	)
	@GetMapping("/elections/{electionId}")
	public ResponseEntity<?> getByElectionId(@PathVariable Long electionId){
		Optional<Election> optionalElection = electionService.getElectionById(electionId);
		if(optionalElection.isPresent())
			return new ResponseEntity<Election>(optionalElection.get(), HttpStatus.OK);
		else
			return new ResponseEntity<String>("Election Not Found",HttpStatus.NOT_FOUND);
	}
	
	@Operation(
			summary = "Update Election REST API",
			description = "Update Election REST API is used to update a particular election in the database"
	)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP Status 200 SUCCESS"
	)
	@PutMapping("/elections/{electionId}")
	public ResponseEntity<?> updateElection(@RequestBody Election election){
		election = electionService.updateElection(election);
		return new ResponseEntity<Election>(election, HttpStatus.OK);
	}
	
	@Operation(
			summary = "Delete Election REST API",
			description = "Delete Election REST API is used to delete a particular election from the database"
	)
	@ApiResponse(
			responseCode = "200",
			description = "HTTP Status 200 SUCCESS"
	)
	@DeleteMapping("/elections/{electionId}")
	public ResponseEntity<?> deleteElection(@PathVariable Long electionId){
		electionService.deleteElectionById(electionId);
		return new ResponseEntity<String>("Deleted Seccesfully", HttpStatus.OK);
	}
	
}
