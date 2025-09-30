package vn.hn.hnvotingservice.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Vote {
	private Long pollId;
	private Integer optionIndex;
}
