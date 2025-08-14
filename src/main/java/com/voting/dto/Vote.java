package com.voting.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Vote {
	private Long pollid;
	private int optionIndex;

}
