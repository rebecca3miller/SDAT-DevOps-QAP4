package com.example.golfclubapi.tournament;

import java.util.ArrayList;
import java.util.List;

import com.example.golfclubapi.member.Member;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Tournament {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tournamentId;
    private String startDate;
    private String endDate;
    private String location;
    private double entryFee;
    private double cashPrizeMoney;

    @ManyToMany
    private List<Member> participatingMembers = new ArrayList<>();

    public Tournament(String startDate, String endDate, String location, double entryFee, double cashPrizeMoney) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.location = location;
        this.entryFee = entryFee;
        this.cashPrizeMoney = cashPrizeMoney;
    }

    public Tournament(Long tournamentId, String startDate, String endDate, String location, double entryFee, double cashPrizeMoney) {
        this.tournamentId = tournamentId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.location = location;
        this.entryFee = entryFee;
        this.cashPrizeMoney = cashPrizeMoney;
    }

    public Tournament() {
        
    }

    public Long getTournamentId() {
        return tournamentId;
    }

    public void setTournamentId(Long tournamentId) {
        this.tournamentId = tournamentId;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getEntryFee() {
        return entryFee;
    }

    public void setEntryFee(double entryFee) {
        this.entryFee = entryFee;
    }

    public double getCashPrizeMoney() {
        return cashPrizeMoney;
    }

    public void setCashPrizeMoney(double cashPrizeMoney) {
        this.cashPrizeMoney = cashPrizeMoney;
    }

    public List<Member> getParticipatingMembers() {
        return participatingMembers;
    }

    public void setParticipatingMembers(List<Member> participatingMembers) {
        this.participatingMembers = participatingMembers;
    }

    
}
