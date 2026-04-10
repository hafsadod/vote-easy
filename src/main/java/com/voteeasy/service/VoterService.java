package com.voteeasy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voteeasy.entity.Candidate;
import com.voteeasy.entity.Vote;
import com.voteeasy.entity.Voter;
import com.voteeasy.exception.DuplicateResourceException;
import com.voteeasy.exception.ResourceNotFoundException;
import com.voteeasy.repository.CandidateRepo;
import com.voteeasy.repository.voterRepo;

import jakarta.transaction.Transactional;

@Service
public class VoterService {
	private voterRepo voterepo;
	private CandidateRepo candidateRepo;
	@Autowired
	public VoterService(voterRepo voterepo, CandidateRepo candidateRepo) {
		this.voterepo = voterepo;
		this.candidateRepo = candidateRepo;
	}
	public Voter registerVoter(Voter voter) {
		if(voterepo.existsByEmail(voter.getEmail())) {
			throw new DuplicateResourceException("voter with email id"+voter.getEmail()+"already exist");
			
		}
		return voterepo.save(voter);
		
	}
	public List<Voter> getAllVoters(){
		return voterepo.findAll();
	}
	public Voter getVoterById(Long id) {
		Voter voter=voterepo.findById(id).orElse(null);
		if(voter==null) {
			throw new ResourceNotFoundException("voter with this id not found");
		}
		return voter;
	}
	public Voter updateVoter(Long id,Voter updatedVoter) {
		Voter voter=voterepo.findById(id).orElse(null);
		if(voter==null) {
			throw new ResourceNotFoundException("voter with id"+id+"not exist");
		}
		if(updatedVoter.getName()!=null) {
		voter.setName(updatedVoter.getName());
		}
		if(updatedVoter.getEmail()!=null) {
			voter.setEmail(updatedVoter.getEmail());
			
		}
		return voterepo.save(voter);
	}
	@Transactional//if voterrepo.delete cathes any exception the vote count that is reduced in the database should undo or it will rollback
	public void deleteVoter(long id) {
		Voter voter=voterepo.findById(id).orElse(null);
		if(voter==null) {
			throw new ResourceNotFoundException("cannot delete voter with id"+id+"has it does not exist");
			
		}
		Vote vote=voter.getVote();
		if(vote!=null) {
			Candidate candidate=vote.getCandidate();
			candidate.setVoteCount(candidate.getVoteCount()-1);
			candidateRepo.save(candidate);
		}
		voterepo.delete(voter);
		
		
	}

	
	

}