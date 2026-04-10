package com.voteeasy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voteeasy.entity.Vote;

public interface VoteRepo extends JpaRepository<Vote, Long> {
	

}