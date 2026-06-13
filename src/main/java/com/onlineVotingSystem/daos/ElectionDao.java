package com.onlineVotingSystem.daos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.onlineVotingSystem.entites.Election;

@Repository
public interface ElectionDao extends JpaRepository<Election, Long>{

}
