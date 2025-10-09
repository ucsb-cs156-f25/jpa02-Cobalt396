package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

import org.junit.jupiter.api.Test;

public class DeveloperTest {

    @Test
    public void testPrivateConstructor() throws Exception {
        // this hack is from https://www.timomeinen.de/2013/10/test-for-private-constructor-to-get-full-code-coverage/
        Constructor<Developer> constructor = Developer.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()),"Constructor is not private");

        constructor.setAccessible(true);
        constructor.newInstance();
    }

    @Test
    public void getName_returns_correct_name() {
        assertEquals("Joseph N.", Developer.getName());
    }

    @Test
    public void getGithubId_returns_correct_githubId() {
        assertEquals("Cobalt396", Developer.getGithubId());
    }

    @Test
    public void getTeam_returns_correct_team() {
        Team t = Developer.getTeam();
        assertEquals("f25-10", t.getName());
    }

    @Test
    public void getTeam_returns_correct_names() {
        Team t = Developer.getTeam();
        assertTrue(t.getMembers().contains("Sarah Y."), "Team should contain Sarah Y.");
        assertTrue(t.getMembers().contains("Joseph N."), "Team should contain Joseph N.");
        assertTrue(t.getMembers().contains("Kham A."), "Team should contain Kham A.");
        assertTrue(t.getMembers().contains("Keigo O."), "Team should contain Keigo O.");
        assertTrue(t.getMembers().contains("Saanvi P."), "Team should contain Saanvi P.");
        assertTrue(t.getMembers().contains("Charlie N."), "Team should contain Charlie N.");
    }

    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

}
