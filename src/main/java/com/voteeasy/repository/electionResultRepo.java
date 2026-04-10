package com.voteeasy.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voteeasy.entity.ElectionResult;

public interface electionResultRepo extends JpaRepository<ElectionResult, Long>{
	Optional<ElectionResult> findByElectionName(String electionName);

}