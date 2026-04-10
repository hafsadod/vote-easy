package com.voteeasy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voteeasy.entity.Voter;

public interface voterRepo extends JpaRepository<Voter, Long>{
	boolean existsByEmail(String Email);
	

}