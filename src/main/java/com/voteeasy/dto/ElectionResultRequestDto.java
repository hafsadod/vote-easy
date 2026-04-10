package com.voteeasy.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class ElectionResultRequestDto {
	@NotBlank(message = "election name is required")
	private String electionName;

}