package vn.hn.hnvotingservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class PollData {
	private String question;
	private List<OptionVote> options = new ArrayList<>();
	
}
