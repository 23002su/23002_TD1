package com.example.SUPNUM_TD1_23002.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SUPNUM_TD1_23002.model.Server;

@Repository
public interface ServerRepository extends JpaRepository<Server, Long> {

}