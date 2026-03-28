package com.rohan.metro.repository;

import com.rohan.metro.entity.Station;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StationRepository extends JpaRepository<Station, Integer> {
    Station findByName(String name);
}