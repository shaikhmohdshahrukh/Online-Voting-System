package com.onlineVotingSystem.daos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.onlineVotingSystem.entites.Vote;

@Repository
public interface VoteDao extends JpaRepository<Vote, Long>{

}
