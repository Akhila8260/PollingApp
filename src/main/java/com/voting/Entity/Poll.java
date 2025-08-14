package com.voting.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "Poll")
public class Poll {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String questions;
	
	@ElementCollection
//	it will take the same id from my primary table and make a new table with options column.
	private List<VotingOptions> options=new ArrayList<>();
//	@ElementCollection
//	create a new table with column id and votes 
//	private List<String> votes=new ArrayList<>();

	

}
