package com.example.golfclubapi.tournament;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.golfclubapi.member.Member;
import com.example.golfclubapi.member.MemberRepository;

@Service
public class TournamentService {

    @Autowired
    private MemberRepository memberRepository;

    @Autowired 
    private TournamentRepository tournamentRepository;

    public String saveTournament(Tournament tournament) {
        tournamentRepository.save(tournament);
        return "Tournament saved successfully";
    }

    public Optional<Tournament> getTournamentById(Long tournamentId) {
        return tournamentRepository.findById(tournamentId);
    }

    public Iterable<Tournament> getAllTournaments() {
        return tournamentRepository.findAll();
    }

    public Iterable<Tournament> findByStartDate(String startDate) {
        return tournamentRepository.findTournamentByStartDate(startDate);
    }

    public Iterable<Tournament> findByLocation(String location) {
        return tournamentRepository.findTournamentByLocation(location);
    }

    public String registerMember(Long tournamentId, Long memberId) {
        Optional<Tournament> tournament = tournamentRepository.findById(tournamentId);
        Optional<Member> member = memberRepository.findById(memberId);

        if (tournament.isPresent() && member.isPresent()) {
            tournament.get().getParticipatingMembers().add(member.get());
            tournamentRepository.save(tournament.get());

            return "Member registered for the tournament successfully";

        }

        return "Tournament or Member not found";
    }

    public Iterable<Member> findMembersByTournamentStartDate(String startDate) {
        
        Iterable<Tournament> tournaments = tournamentRepository.findTournamentByStartDate(startDate);
        List<Member> members = new ArrayList<>();

        for (Tournament tournament : tournaments) {
            for (Member member : tournament.getParticipatingMembers()) {
                if (!members.contains(member)) {
                    members.add(member);
                }
            }
        }

        return members;
    }
}
