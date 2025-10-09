package edu.ucsb.cs156.spring.hello;

/**
 * A class with static methods to provide information about the developer.
 */

public class Developer {

    // This class is not meant to be instantiated
    // so we make the constructor private

    private Developer() {}
    
    /**
     * Get the name of the developer
     */

    public static String getName() {
        return "Joseph N.";
    }

    /**
     * Get the github id of the developer
     * @return github id of the developer
     */

    public static String getGithubId() {
        return "Cobalt396";
    }

    /**
     * Get the developers team
     * @return developers team as a Java object
     */
    
    public static Team getTeam() {
        Team team = new Team("f25-10");
        team.addMember("Sarah Hu");
        team.addMember("Joseph Alexander");
        team.addMember("Kham");
        team.addMember("Keigo");
        team.addMember("Saanvi");
        team.addMember("Charlie");
        return team;
    }
}
