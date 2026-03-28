package com.rohan.metro.repository;

import com.rohan.metro.entity.Connection;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConnectionRepository extends JpaRepository<Connection, Integer> {
    List<Connection> findByFromStation(String fromStation);
    List<Connection> findByFromStationAndToStation(String from, String to);
}