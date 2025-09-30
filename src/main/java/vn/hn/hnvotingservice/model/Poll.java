package vn.hn.hnvotingservice.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.hn.hnvotingservice.dto.OptionVote;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@NoArgsConstructor
public class Poll {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String question;
	
	@ElementCollection
	private List<OptionVote> options = new ArrayList<>();
	
}
