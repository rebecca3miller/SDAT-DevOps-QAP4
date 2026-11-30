package com.example.golfclubapi.tournament;

import com.example.golfclubapi.member.Member;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tournaments")
public class TournamentController {

    @Autowired
    private TournamentService tournamentService;

    @PostMapping()
    public ResponseEntity<String> saveNewTournament(@RequestBody Tournament tournament) {
        return ResponseEntity.ok(tournamentService.saveTournament(tournament));
    }

    @GetMapping("/getAllTournaments")
    public ResponseEntity<Iterable<Tournament>> getAllTournaments() {
        return ResponseEntity.ok(tournamentService.getAllTournaments());
    }

    @GetMapping("/{tournamentId}")
    public ResponseEntity<Tournament> getTournamentById(@PathVariable Long tournamentId) {
        return ResponseEntity.of(tournamentService.getTournamentById(tournamentId));
    }


    @GetMapping("/searchByStartDate/{startDate}")
    public ResponseEntity<Iterable<Tournament>> findByStartDate(@PathVariable String startDate) {
        return ResponseEntity.ok(tournamentService.findByStartDate(startDate));
    }

    @GetMapping("/searchByLocation/{location}")
    public ResponseEntity<Iterable<Tournament>> findByLocation(@PathVariable String location) {
        return ResponseEntity.ok(tournamentService.findByLocation(location));
    }

    @PostMapping("/registerMember/{tournamentId}/{memberId}")
    public ResponseEntity<String> registerMember(@PathVariable Long tournamentId, @PathVariable Long memberId) {
        return ResponseEntity.ok(tournamentService.registerMember(tournamentId, memberId));
    }

    @GetMapping("/searchMembersByStartDate/{startDate}")
    public ResponseEntity<Iterable<Member>> findMembersByTournamentStartDate(@PathVariable String startDate) {
        return ResponseEntity.ok(tournamentService.findMembersByTournamentStartDate(startDate));
    }

}
