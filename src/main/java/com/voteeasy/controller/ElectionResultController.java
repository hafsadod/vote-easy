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

import com.voteeasy.dto.ElectionResultRequestDto;
import com.voteeasy.dto.ElectionResultResponseDto;
import com.voteeasy.entity.ElectionResult;
import com.voteeasy.service.ElectionResultService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/election-result")
@CrossOrigin
public class ElectionResultController {
	private ElectionResultService electionResultService;
	@Autowired

	public ElectionResultController(ElectionResultService electionResultService) {
		this.electionResultService = electionResultService;
	}
	@PostMapping("/declare")
	public ResponseEntity<ElectionResultResponseDto> declareElectionResult(@RequestBody @Valid ElectionResultRequestDto dto){
		ElectionResult electionResult=electionResultService.declareElectionResult(dto.getElectionName());
		ElectionResultResponseDto responseDto=new ElectionResultResponseDto();
		responseDto.setElectionName(electionResult.getElectionName());
		responseDto.setTotalVotes(electionResult.getTotalVotes());
		responseDto.setWinnerId(electionResult.getWinnerId());
		responseDto.setWinnerVotes(electionResult.getWinner().getVoteCount());
		return new ResponseEntity<ElectionResultResponseDto>(responseDto,HttpStatus.OK);
	}
	@GetMapping
	public ResponseEntity<List<ElectionResult>> getAllResult(){
		List<ElectionResult> results=electionResultService.getAllResults();
		return new ResponseEntity<List<ElectionResult>>(results,HttpStatus.OK);
	}
	
	
	

}