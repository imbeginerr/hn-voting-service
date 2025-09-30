package vn.hn.hnvotingservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.hn.hnvotingservice.dto.PollData;
import vn.hn.hnvotingservice.dto.Vote;
import vn.hn.hnvotingservice.model.Poll;
import vn.hn.hnvotingservice.service.PollService;

import java.util.List;

@RestController
@RequestMapping("/poll")
public class PollController {

	private final PollService pollService;
	
	public PollController(PollService pollService) {
		this.pollService = pollService;
	}
	
	@PostMapping
	public ResponseEntity<PollData> createPoll(@RequestBody PollData pollData) {
		return ResponseEntity.ok(pollService.createPoll(pollData));
	}
	
	@GetMapping
	public ResponseEntity<List<PollData>> getPolls() {
		return ResponseEntity.ok(pollService.getPolls());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<PollData> getPoll(@PathVariable Long id) {
		if (pollService.getPoll(id) != null)
			return ResponseEntity.ok(pollService.getPoll(id));
		return ResponseEntity.notFound().build();
	}
	
	@PostMapping("/vote")
	public ResponseEntity<PollData> vote(@RequestBody Vote vote) {
		return ResponseEntity.ok(pollService.vote(vote.getPollId(), vote.getOptionIndex()));
	}
}
