package com.voting.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voting.Entity.Poll;
import com.voting.Entity.VotingOptions;
import com.voting.Repository.PollRepository;

@Service
public class PollServices {
	@Autowired
	 private PollRepository pollrepo;
	
	public Poll createPoll(Poll poll) {
		return pollrepo.save(poll);
	}
	
	public List<Poll> getallpolls(){
		return pollrepo.findAll();
	}
	
	public Optional<Poll> getpollbyid(long id) {
		return pollrepo.findById(id);
	}
	
	public void vote(long pollid,int optionIndex) {
//		get poll object from bd
		Poll poll=pollrepo.findById(pollid)
				.orElseThrow(()-> new RuntimeException("poll not found"));
		
//		get all options 
		List<VotingOptions> options=poll.getOptions();
//		if index for vote is not valid ,throw an error
		if(optionIndex<0 ||optionIndex>=options.size()) {
			throw new IllegalArgumentException("invalid option index");
		}
//		get selected options
		VotingOptions selectedoption=options.get(optionIndex);
//		increment vote for selected option
		selectedoption.setVotecount(selectedoption.getVotecount()+1);
//		save incremented vote option into the database
		pollrepo.save(poll);
		
	}
	
	

}
