package com.onlineVotingSystem.daos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.onlineVotingSystem.entites.Candidate;

@Repository
public interface CandidateDao extends JpaRepository<Candidate, Long>{

}
