package vn.hn.hnvotingservice.dto;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class OptionVote {
	private String voteOption;
	private Long voteCount;
}
