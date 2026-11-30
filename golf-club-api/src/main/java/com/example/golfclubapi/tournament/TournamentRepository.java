package com.example.golfclubapi.tournament;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository 
public interface TournamentRepository extends JpaRepository<Tournament, Long> {

    Iterable<Tournament> findTournamentByStartDate(String startDate);

    Iterable<Tournament> findTournamentByLocation(String location);
}
