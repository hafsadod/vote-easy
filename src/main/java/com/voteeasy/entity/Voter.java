package com.voteeasy.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
public class Voter {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotBlank(message = "Name is required")
	private String name;
	@NotBlank(message = "email is required")
	@Email(message="email format not valid")
	private String email;
	private boolean hasvoted=false;
	@OneToOne(mappedBy = "voter",cascade = CascadeType.ALL)
	@JsonIgnore//it is an annotation if it put above a field when convering a object to json body ignore this particular fielde
	private Vote vote;

}