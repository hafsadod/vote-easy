package com.voteeasy.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.voteeasy.entity.Candidate;
import com.voteeasy.entity.Vote;
import com.voteeasy.entity.Voter;
import com.voteeasy.exception.ResourceNotFoundException;
import com.voteeasy.exception.VoteNotAllowedException;
import com.voteeasy.repository.CandidateRepo;
import com.voteeasy.repository.VoteRepo;
import com.voteeasy.repository.voterRepo;

import jakarta.transaction.Transactional;
@Service

public class VotingService {
	private VoteRepo voterepo;
	private CandidateRepo candidateRepo;
	private voterRepo voterepository;
	public VotingService(VoteRepo voterepo, CandidateRepo candidateRepo, voterRepo voterepository) {
		this.voterepo = voterepo;
		this.candidateRepo = candidateRepo;
		this.voterepository = voterepository;
	}
	@Transactional
	public Vote castVote(Long voterId, Long candidateId) {

	    Voter voter = voterepository.findById(voterId)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Voter not found with id " + voterId));

	    Candidate candidate = candidateRepo.findById(candidateId)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Candidate not found with id " + candidateId));

	    if (voter.isHasvoted()) {
	        throw new VoteNotAllowedException("Voter has already casted the vote");
	    }

	    Vote vote = new Vote();
	    vote.setVoter(voter);
	    vote.setCandidate(candidate);

	    voterepo.save(vote);

	    candidate.setVoteCount(candidate.getVoteCount() + 1);
	    voter.setHasvoted(true);

	    return vote;
	}
	public List<Vote> getAllVotes(){
		return voterepo.findAll();
	}

}