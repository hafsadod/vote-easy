package com.voteeasy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VoteRequestDto {
	@NotNull(message = "voter id is required")
	Long voterId;
	@NotNull(message = "candidate id is required")
	Long candidateId;

}