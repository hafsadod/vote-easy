package com.voteeasy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.voteeasy.entity.Voter;
import com.voteeasy.service.VoterService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/voters")
@CrossOrigin//it ensures if the request comes from another server the spring shouldn't cancel that request and if our frontend and backend are running in different server it must connect
public class VoterController {
	private VoterService voterService;
	@Autowired
	public VoterController(VoterService voterService) {
		this.voterService = voterService;
	}
	@PostMapping("/register")//Routes are the URLs (paths) through which a client (browser, Postman, frontend) communicates with your backend application.
	public ResponseEntity<Voter> registerVoter(@RequestBody @Valid Voter voter){
		Voter savedVoter=voterService.registerVoter(voter);
		return new ResponseEntity<Voter>(savedVoter,HttpStatus.CREATED);//201
		
	}
	@GetMapping("/{id}")
	public ResponseEntity<Voter> getVoterById(@PathVariable Long id){
		Voter voter=voterService.getVoterById(id);
		return new ResponseEntity<Voter>(voter,HttpStatus.OK);
		
	}
	@GetMapping()
	public ResponseEntity<List<Voter>> getAllVoter(){
		List<Voter> voterList=voterService.getAllVoters();
		return new ResponseEntity<List<Voter>>(voterList,HttpStatus.OK);
		
		
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<Voter> updateVoter(@PathVariable Long id,@RequestBody Voter voter){
		Voter updateVoter=voterService.updateVoter(id, voter);
		return new ResponseEntity<Voter>(updateVoter,HttpStatus.OK);
		
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteVoter(@PathVariable Long id){
		voterService.deleteVoter(id);
		return new ResponseEntity<String>("voter with id:"+id+"deleted",HttpStatus.OK);
		
		
	}
	
	
	

}