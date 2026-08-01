package com.nt.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nt.Entity.Tourist;

@Repository
public interface ITouristRepo extends JpaRepository<Tourist, Integer> {

}
