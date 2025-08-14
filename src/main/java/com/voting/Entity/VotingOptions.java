package com.voting.Entity;

import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Embeddable
public class VotingOptions {
	
	private String optionText;
	private long votecount=0L;

}
