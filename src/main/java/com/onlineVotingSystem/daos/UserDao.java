package com.onlineVotingSystem.daos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.onlineVotingSystem.entites.User;

@Repository
public interface UserDao extends JpaRepository<User, Long>{

	Optional<User> getByUserName(String userName);

}
