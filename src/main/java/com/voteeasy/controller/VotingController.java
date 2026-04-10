package com.voteeasy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.voteeasy.dto.VoteRequestDto;
import com.voteeasy.dto.VoteResponseDto;
import com.voteeasy.entity.Vote;
import com.voteeasy.service.VotingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/votes")
@CrossOrigin
public class VotingController {
	private VotingService votingService;
	@Autowired
	public VotingController(VotingService votingService) {
		this.votingService = votingService;
	}
	@PostMapping("/cast")
	public ResponseEntity<VoteResponseDto> castVote(@RequestBody @Valid VoteRequestDto requestDto){
	Vote vote=votingService.castVote(requestDto.getVoterId(), requestDto.getCandidateId());
		VoteResponseDto dto=new VoteResponseDto("vote casted succesfully",true,vote.getVoterId(),vote.getCandidateId());
		return new ResponseEntity<VoteResponseDto>(dto,HttpStatus.CREATED);
	}
	@GetMapping("/getvotes")
	public ResponseEntity<List<Vote>> getAllVotes(){
		List<Vote> voteList=votingService.getAllVotes();
		return new ResponseEntity<List<Vote>>(voteList,HttpStatus.OK);
	}
	
	

}