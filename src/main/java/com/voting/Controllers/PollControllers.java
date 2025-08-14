package com.voting.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.voting.Entity.Poll;
import com.voting.dto.Vote;
import com.voting.services.PollServices;

@RestController
@RequestMapping("/api/polls")
@CrossOrigin(origins = "http://localhost:4200/")
public class PollControllers {
	@Autowired
	private PollServices pollservice;
	@PostMapping
	public Poll createPoll(@RequestBody Poll poll) {
		System.out.println(poll);
		return pollservice.createPoll(poll);
	}
	@GetMapping("/all")
	public List<Poll> getallpolls(){
		return pollservice.getallpolls();
	}
	@GetMapping("/{id}")
	public ResponseEntity<Poll> getpollByid(@PathVariable long id) {
		return pollservice.getpollbyid(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.noContent()
						.build());
	}
	
//	post request
//	vote object
//	-> vote service
	@PostMapping("/vote")
	public void vote(@RequestBody Vote vote) {
		pollservice.vote(vote.getPollid(), vote.getOptionIndex());
	}
}
