package com.voteeasy.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoteResponseDto {
	private String message;
	private boolean sucess;
	private Long voterId;
	private Long candidateId;
	

}