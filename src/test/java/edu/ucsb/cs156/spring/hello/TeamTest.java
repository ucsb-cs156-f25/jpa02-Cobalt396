package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;
    Team team1;
    Team team2;
    int notTeam = 10;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void equals_itself() {
        assertTrue(team.equals(team), "Team should equal itself");
    }

    @Test
    public void equals_other_type() {
        assertFalse(team.equals(notTeam));
    }

    @Test
    public void equals_match_name_match_members() {
        team1 = new Team("test-team1");
        team1.addMember("Tester T.");
        team2 = new Team("test-team1");
        team2.addMember("Tester T.");
        assertTrue(team1.equals(team2));
    }

    @Test
    public void equals_match_name_not_members() {
        team1 = new Team("test-team");
        team1.addMember("Tester T.");
        assertFalse(team.equals(team1));
    }

    @Test
    public void equals_not_name_match_team() {
        team1 = new Team("test-team1");
        team1.addMember("Tester T.");
        team1.addMember("Trialer T.");
        team1.addMember("Examiner E.");
        team2 = new Team("test-team2");
        team2.addMember("Tester T.");
        team2.addMember("Trialer T.");
        team2.addMember("Examiner E.");
        assertFalse(team1.equals(team2));
    }

    @Test
    public void equals_not_name_not_team() {
        team1 = new Team("test-team1");
        team1.addMember("Tester T.");
        team2 = new Team("test-team2");
        team2.addMember("Examiner E.");
        assertFalse(team1.equals(team2));
    }

    @Test
    public void hashCode_correct_hash() {
        int result = team.hashCode();
        int expectedRes = -1226298695;
        assertEquals(result, expectedRes);
    }

    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

}
