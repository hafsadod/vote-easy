package com.voteeasy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voteeasy.entity.Candidate;
import com.voteeasy.entity.Vote;
import com.voteeasy.exception.ResourceNotFoundException;
import com.voteeasy.repository.CandidateRepo;

@Service
public class CandidateService {
	private CandidateRepo candidateRepo;
	@Autowired

	public CandidateService(CandidateRepo candidateRepo) {
		this.candidateRepo = candidateRepo;
	}
	public Candidate addCandidate(Candidate candidate) {
		return candidateRepo.save(candidate);
		
	}
	public List<Candidate> getAllCandidates(){
		return candidateRepo.findAll();
	}
	public Candidate getCandidateById(Long id) {
		Candidate candidate=candidateRepo.findById(id).orElse(null);
		if(candidate==null) {
			throw new ResourceNotFoundException("candidate with id:"+id+"is not present");
			
		}
		return candidate;
	}
	public Candidate updateCandidate(Long id,Candidate updatedcandidate) {
		Candidate candidate=getCandidateById(id);
		if(updatedcandidate.getName()!=null) {
			candidate.setName(updatedcandidate.getName());
		}
		if(updatedcandidate.getParty()!=null) {
			candidate.setParty(updatedcandidate.getParty());
		}
		return candidateRepo.save(candidate);
		
		
	}
	public void deleteCandidate(Long id) {
		Candidate candidate=getCandidateById(id);
		List<Vote> votes=candidate.getVote();
		for(Vote v:votes) {
			v.setCandidate(null);
		}
		candidate.getVote().clear();
		candidateRepo.delete(candidate);
		
		
	}
	

}