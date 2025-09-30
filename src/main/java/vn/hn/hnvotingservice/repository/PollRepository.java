package vn.hn.hnvotingservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.hn.hnvotingservice.model.Poll;

@Repository
public interface  PollRepository extends JpaRepository<Poll, Long> {

}
