package vn.hn.hnvotingservice.service;

import org.springframework.stereotype.Service;
import vn.hn.hnvotingservice.dto.OptionVote;
import vn.hn.hnvotingservice.dto.PollData;
import vn.hn.hnvotingservice.dto.Vote;
import vn.hn.hnvotingservice.model.Poll;
import vn.hn.hnvotingservice.repository.PollRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class PollService {
	
	private final PollRepository  pollRepository;
	
	public PollService(PollRepository pollRepository) {
		this.pollRepository = pollRepository;
	}
	
	public PollData createPoll(PollData pollData) {
		Poll poll = new Poll();
		return  convertToPollData(save(poll, pollData));
	}
	
	private PollData convertToPollData(Poll poll) {
		PollData  pollData = new PollData();
		pollData.setQuestion(poll.getQuestion());
		pollData.setOptions(poll.getOptions());
		return pollData;
	}
	
	private Poll save(Poll poll, PollData pollData) {
		poll.setQuestion(pollData.getQuestion());
		poll.setOptions(pollData.getOptions());
		return pollRepository.save(poll);
	}
	
	public List<PollData> getPolls() {
		List<Poll> polls = pollRepository.findAll();
		return polls.stream().map(this::convertToPollData).toList();
	}
	
	public PollData getPoll(Long id) {
		Optional<Poll> optionalPoll = pollRepository.findById(id);
		return optionalPoll.map(this::convertToPollData).orElse(null);
	}
	
	public PollData vote(Long pollId, int optionIndex) {
		Poll poll = pollRepository.findById(pollId).orElseThrow(() -> new RuntimeException("Poll not found"));
		List<OptionVote> optionVotes = poll.getOptions();
		if (optionIndex >= optionVotes.size() || optionIndex < 0){
			throw new IllegalArgumentException("Invalid option index");
		}
		OptionVote selectedOption = optionVotes.get(optionIndex);
		
		selectedOption.setVoteCount(selectedOption.getVoteCount() + 1);
		pollRepository.save(poll);
		return convertToPollData(poll);
	}
}
